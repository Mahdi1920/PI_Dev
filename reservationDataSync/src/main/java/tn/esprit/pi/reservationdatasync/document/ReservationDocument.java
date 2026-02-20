package tn.esprit.pi.reservationdatasync.document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "reservations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDocument {

    @Id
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
