package PLMS.org.com.pl.repository;

import PLMS.org.com.pl.entity.Ticket;
import PLMS.org.com.pl.entity.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByVehicle_PlateNoAndStatus(String plateNo, TicketStatus status);
}
