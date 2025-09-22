package PLMS.org.com.pl.entity;

import PLMS.org.com.pl.entity.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "ticket")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    private ParkingSlot slot;
    private Instant entryTime;
    private Instant exitTime;

    @Enumerated(EnumType.STRING)
    private TicketStatus status = TicketStatus.ACTIVE;
}
