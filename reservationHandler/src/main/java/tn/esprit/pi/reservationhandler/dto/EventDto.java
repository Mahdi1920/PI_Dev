package tn.esprit.pi.reservationhandler.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventDto {
    private String id;
    private String name;
    private String description;
    private LocalDateTime eventDate;
    private String location;
    private Integer maxCapacity;
    private Integer availableSeats;
    private Double ticketPrice;
    private String status; // ACTIVE, CANCELLED, COMPLETED
}
