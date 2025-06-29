package tn.esprit.pi.reservationreader.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {

    private String reservationId;
    private String eventId;
    private String userId;
    private Integer seatCount;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String userEmail;
    private String eventName;
    private LocalDateTime eventDate;
    private Double totalPrice;
}
