package tn.esprit.pi.reservationhandler.dto;

import lombok.Data;
import tn.esprit.pi.reservationhandler.entities.Reservation.ReservationStatus;

import java.time.LocalDateTime;

@Data
public class ReservationResponse {

    private String id;
    private String eventId;
    private String userId;
    private Integer seatCount;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String userEmail;
    private String eventName;
    private LocalDateTime eventDate;
    private Double totalPrice;
}
