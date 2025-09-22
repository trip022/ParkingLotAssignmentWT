package PLMS.org.com.pl.service.allocation;

import PLMS.org.com.pl.entity.ParkingSlot;
import PLMS.org.com.pl.entity.enums.SlotType;

import java.util.Optional;

public interface AllocationStrategy {
    Optional<ParkingSlot> allocateSlot(SlotType type);
}