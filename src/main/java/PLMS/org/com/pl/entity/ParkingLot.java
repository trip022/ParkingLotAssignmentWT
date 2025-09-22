package PLMS.org.com.pl.entity;

import PLMS.org.com.pl.entity.enums.SlotType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "vehicle")
@Data
public class ParkingLot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String plateNo;

    @Enumerated(EnumType.STRING)
    private SlotType type;

    private String ownerId;
}
