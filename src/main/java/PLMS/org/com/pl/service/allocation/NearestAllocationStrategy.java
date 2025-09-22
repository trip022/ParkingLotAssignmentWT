package PLMS.org.com.pl.service.allocation;

import PLMS.org.com.pl.entity.ParkingSlot;
import PLMS.org.com.pl.entity.enums.SlotType;
import PLMS.org.com.pl.repository.ParkingSlotRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class NearestAllocationStrategy implements AllocationStrategy {
    private final ParkingSlotRepository slotRepository;

    public NearestAllocationStrategy(ParkingSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @Override
    @Transactional
    public Optional<ParkingSlot> allocateSlot(SlotType type) {
        // This method uses the repository method with PESSIMISTIC_WRITE lock
        return slotRepository.findNearestFreeSlotForType(type);
    }
}