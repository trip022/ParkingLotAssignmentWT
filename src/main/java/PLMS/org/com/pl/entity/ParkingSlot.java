package PLMS.org.com.pl.entity;

import PLMS.org.com.pl.entity.enums.SlotStatus;
import PLMS.org.com.pl.entity.enums.SlotType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_slot", indexes = {@Index(columnList = "floor,position")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int floor;
    private int position;

    @Enumerated(EnumType.STRING)
    private SlotType type;

    @Enumerated(EnumType.STRING)
    private SlotStatus status = SlotStatus.FREE;
}

