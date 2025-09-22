package PLMS.org.com.pl.controller;

import PLMS.org.com.pl.entity.ParkingSlot;
import PLMS.org.com.pl.entity.enums.SlotStatus;
import PLMS.org.com.pl.entity.enums.SlotType;
import PLMS.org.com.pl.repository.ParkingSlotRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ParkingSlotRepository slotRepository;

    public AdminController(ParkingSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/slot")
    public ParkingSlot addSlot(@RequestParam int floor, @RequestParam int
            position, @RequestParam SlotType type) {

    ParkingSlot s = new ParkingSlot();
    s.setFloor(floor); s.setPosition(position); s.setType(type);
    s.setStatus(SlotStatus.FREE);
    return slotRepository.save(s);
    }
}