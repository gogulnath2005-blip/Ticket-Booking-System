package com.seatlock.dto;
import jakarta.validation.constraints.*; import java.util.List;
public class Requests {
 public record Register(@NotBlank String fullName,@Email @NotBlank String email,@Size(min=8) String password){}
 public record Login(@Email @NotBlank String email,@NotBlank String password){}
 public record LockSeats(@NotNull Long eventId,@NotNull Long userId,@NotEmpty List<Long> seatIds){}
 public record Confirm(@NotBlank String token,@NotNull Long userId,@NotBlank String paymentMethod){}
 public record EventCreate(@NotBlank String title,String description,String category,String venue,String city,
                           @NotBlank String eventDate,String posterUrl){}
}
