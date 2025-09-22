package PLMS.org.com.pl.controller;

import PLMS.org.com.pl.dto.EntryResponseDto;
import PLMS.org.com.pl.dto.ReceiptDto;
import PLMS.org.com.pl.entity.Payment;
import PLMS.org.com.pl.entity.Ticket;
import PLMS.org.com.pl.entity.enums.SlotType;
import PLMS.org.com.pl.service.ParkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/entry")
    public ResponseEntity<EntryResponseDto> enter(@RequestParam String
                                                          plateNo,
                                                  @RequestParam SlotType
                                                          type,
                                                  @RequestParam(required =
                                                          false) String ownerName,
                                                  @AuthenticationPrincipal
                                                  OidcUser user) {
        Ticket t = parkingService.vehicleEntry(plateNo, type, ownerName ==
                null ? user.getEmail() : ownerName);
        EntryResponseDto dto = new EntryResponseDto(t.getId(),
                t.getSlot().getId(), t.getEntryTime());
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/exit")
    public ResponseEntity<ReceiptDto> exitAndPay(@RequestParam String
                                                         plateNo) {
        Payment p = parkingService.exitAndPay(plateNo);
        ReceiptDto r = new ReceiptDto(p.getTicket().getId(), p.getAmount(),
                p.getTimestamp());
        return ResponseEntity.ok(r);
    }
}