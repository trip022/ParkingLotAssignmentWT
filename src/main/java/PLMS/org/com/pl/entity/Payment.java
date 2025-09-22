package PLMS.org.com.pl.entity;


import PLMS.org.com.pl.entity.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    private Ticket ticket;

    private double amount;
    @Enumerated(EnumType.STRING)

    private PaymentStatus status = PaymentStatus.PENDING;

    private Instant timestamp;
}
