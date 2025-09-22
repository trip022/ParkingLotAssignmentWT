package PLMS.org.com.pl.service;

import PLMS.org.com.pl.entity.ParkingSlot;
import PLMS.org.com.pl.entity.Payment;
import PLMS.org.com.pl.entity.Ticket;
import PLMS.org.com.pl.entity.Vehicle;
import PLMS.org.com.pl.entity.enums.PaymentStatus;
import PLMS.org.com.pl.entity.enums.SlotStatus;
import PLMS.org.com.pl.entity.enums.SlotType;
import PLMS.org.com.pl.entity.enums.TicketStatus;
import PLMS.org.com.pl.repository.ParkingSlotRepository;
import PLMS.org.com.pl.repository.TicketRepository;
import PLMS.org.com.pl.repository.VehicleRepository;
import PLMS.org.com.pl.service.allocation.AllocationStrategy;
import PLMS.org.com.pl.util.PricingRules;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@Service
public class ParkingService {
    private final VehicleRepository vehicleRepository;
    private final TicketRepository ticketRepository;
    private final ParkingSlotRepository slotRepository;
    private final AllocationStrategy allocationStrategy;
    private final PaymentService paymentService;
    public ParkingService(VehicleRepository vehicleRepository,TicketRepository ticketRepository,
                          ParkingSlotRepository slotRepository,
                          AllocationStrategy allocationStrategy,
                          PaymentService paymentService) {
        this.vehicleRepository = vehicleRepository;
        this.ticketRepository = ticketRepository;
        this.slotRepository = slotRepository;
        this.allocationStrategy = allocationStrategy;
        this.paymentService = paymentService;
    }
    @Transactional
    public Ticket vehicleEntry(String plateNo, SlotType type, String
            ownerName) {
// Reject duplicate active ticket
        Optional<Ticket> existing =
                ticketRepository.findByVehicle_PlateNoAndStatus(plateNo,
                        TicketStatus.ACTIVE);
        if(existing.isPresent()) throw new IllegalStateException("Vehicle already inside: " + plateNo);
        Vehicle vehicle = vehicleRepository.findByPlateNo(plateNo)
                .orElseGet(() -> vehicleRepository.save(new Vehicle(null,plateNo, type, ownerName)));
// allocate slot
        Optional<ParkingSlot> optSlot =
                allocationStrategy.allocateSlot(type);
        if(optSlot.isEmpty()) throw new IllegalStateException("Parking Full for type: " + type);
        ParkingSlot slot = optSlot.get();
        slot.setStatus(SlotStatus.OCCUPIED);
        slotRepository.save(slot);
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setSlot(slot);
        ticket.setEntryTime(Instant.now());
        ticket.setStatus(TicketStatus.ACTIVE);
        return ticketRepository.save(ticket);
    }
    @Transactional
    public Payment exitAndPay(String plateNo) {
        Ticket ticket =
                ticketRepository.findByVehicle_PlateNoAndStatus(plateNo, TicketStatus.ACTIVE)
                        .orElseThrow(() -> new IllegalStateException("No active ticket for vehicle: " + plateNo));
        ticket.setExitTime(Instant.now());
        Duration duration = Duration.between(ticket.getEntryTime(),
                ticket.getExitTime());
        double amount =
                PricingRules.computeCharge(ticket.getVehicle().getType(), duration);
// charge
        Payment payment = paymentService.charge(ticket, amount);
        if (payment.getStatus() != PaymentStatus.SUCCESS) {
            throw new IllegalStateException("Payment failed");
        }
// free slot and close ticket
        ParkingSlot slot = ticket.getSlot();
        slot.setStatus(SlotStatus.FREE);
        slotRepository.save(slot);
        ticket.setStatus(TicketStatus.COMPLETED);
        ticketRepository.save(ticket);
        return payment;
    }
}