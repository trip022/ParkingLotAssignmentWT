package PLMS.org.com.pl.entity;

import PLMS.org.com.pl.entity.enums.SlotType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehicle", uniqueConstraints = @UniqueConstraint(columnNames = "plate_no"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plateNo", nullable = false)
    private String plateNo;

    @Enumerated(EnumType.STRING)
    private SlotType type;

    private String ownerName; // for demo
}