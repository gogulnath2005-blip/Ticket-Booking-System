package com.seatlock.repository;
import com.seatlock.entity.Booking; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface BookingRepository extends JpaRepository<Booking,Long>{ List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId); }
