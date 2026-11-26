package com.seatlock.repository;
import com.seatlock.entity.SeatLock; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime; import java.util.*;
public interface SeatLockRepository extends JpaRepository<SeatLock,Long>{
 @Query("select l from SeatLock l where l.event.id=:eventId and l.seat.id=:seatId and l.expiresAt>:now")
 Optional<SeatLock> findActive(@Param("eventId") Long eventId,@Param("seatId") Long seatId,@Param("now") LocalDateTime now);
 Optional<SeatLock> findByToken(String token);
 List<SeatLock> findByExpiresAtBefore(LocalDateTime now);
 void deleteByToken(String token);
}
