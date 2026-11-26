package com.seatlock.config;

import com.seatlock.entity.Event;
import com.seatlock.entity.Seat;
import com.seatlock.repository.EventRepository;
import com.seatlock.repository.SeatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class SeatDataInitializer {
    @Bean
    CommandLineRunner createDefaultSeats(EventRepository events, SeatRepository seats) {
        return args -> {
            List<Event> allEvents = events.findAll();
            for (Event event : allEvents) {
                if (seats.findByEventId(event.getId()).isEmpty()) {
                    for (int row = 0; row < 8; row++) {
                        String rowName = String.valueOf((char) ('A' + row));
                        String category = row < 2 ? "VIP" : row < 5 ? "PREMIUM" : "REGULAR";
                        for (int number = 1; number <= 10; number++) {
                            seats.save(new Seat(event, rowName, number, category));
                        }
                    }
                }
            }
        };
    }
}
