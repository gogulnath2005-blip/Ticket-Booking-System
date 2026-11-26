package com.seatlock.repository;
import com.seatlock.entity.BookingSeat; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface BookingSeatRepository extends JpaRepository<BookingSeat,Long>{
 boolean existsByEventIdAndSeatId(Long eventId,Long seatId);
 List<BookingSeat> findByEventId(Long eventId);
}
