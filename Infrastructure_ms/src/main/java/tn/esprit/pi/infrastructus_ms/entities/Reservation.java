package tn.esprit.pi.infrastructus_ms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;


import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Reservation extends BaseEntity {

     @NotNull(message = "Reservation date is required")
     @PastOrPresent(message = "Reservation date cannot be in the future")
     LocalDate reservationDate;

     @NotBlank(message = "User ID is required")
     @Size(min = 1, max = 100, message = "User ID must be between 1 and 100 characters")
     String userId;

     @NotNull(message = "Start date is required")
     @FutureOrPresent(message = "Start date must be today or in the future")
     LocalDate startDate;

     @NotNull(message = "End date is required")
     @Future(message = "End date must be in the future")
     LocalDate endDate;

     @NotBlank(message = "Status is required")
     String status;

     @NotNull(message = "Infrastructure is required")
     @ManyToOne(optional = false)
     @JoinColumn(name = "infrastructure_id")
     Infrastructure infrastructure;
}