package tn.esprit.pi.reservationdatasync.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationEvent {

    private String type; // RESERVATION_CREATED, RESERVATION_CANCELLED
    private String reservationId;
    private String eventId;
    private String userId;
    private Integer seatCount;
    private String status;
    private LocalDateTime timestamp;
    private String userEmail;
    private String eventName;
    private LocalDateTime eventDate;
    private Double totalPrice;
}
