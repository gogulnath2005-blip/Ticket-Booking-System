package com.seatlock.repository;
import com.seatlock.entity.Seat; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType; import java.util.*;
public interface SeatRepository extends JpaRepository<Seat,Long>{
 List<Seat> findByEventId(Long eventId);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select s from Seat s where s.id=:id") Optional<Seat> lockById(@Param("id") Long id);
}
