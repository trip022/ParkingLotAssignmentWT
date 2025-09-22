package PLMS.org.com.pl.service;

import PLMS.org.com.pl.entity.Payment;
import PLMS.org.com.pl.entity.Ticket;
import PLMS.org.com.pl.entity.enums.PaymentStatus;
import PLMS.org.com.pl.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository){
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public Payment charge(Ticket ticket, double amount){
        // Simulated payment gateway. In real world, call external provider.
        Payment p = new Payment();
        p.setTicket(ticket);
        p.setAmount(amount);
        p.setTimestamp(Instant.now());
// simulate success
        p.setStatus(PaymentStatus.SUCCESS);
        return paymentRepository.save(p);
    }
}