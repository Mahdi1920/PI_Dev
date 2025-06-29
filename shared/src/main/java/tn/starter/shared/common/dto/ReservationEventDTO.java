package tn.starter.shared.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Shared DTO for reservation events across microservices
 * Used for Kafka messaging between reservationHandler and reservationDataSync
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationEventDTO {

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
