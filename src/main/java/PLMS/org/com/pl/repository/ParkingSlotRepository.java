package PLMS.org.com.pl.repository;

import PLMS.org.com.pl.entity.ParkingSlot;
import PLMS.org.com.pl.entity.enums.SlotType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot,
        Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ParkingSlot s WHERE s.status = 'FREE' AND s.type= :type ORDER BY s.floor ASC, s.position ASC")
    Optional<ParkingSlot> findNearestFreeSlotForType(@Param("type") SlotType type);
}
