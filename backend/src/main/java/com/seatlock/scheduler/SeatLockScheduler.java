package com.seatlock.scheduler;
import com.seatlock.repository.SeatLockRepository; import org.springframework.scheduling.annotation.Scheduled; import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional; import java.time.LocalDateTime;
@Component
public class SeatLockScheduler {
 private final SeatLockRepository repo; public SeatLockScheduler(SeatLockRepository r){repo=r;}
 @Scheduled(fixedDelay=30000) @Transactional public void clearExpired(){repo.deleteAll(repo.findByExpiresAtBefore(LocalDateTime.now()));}
}
