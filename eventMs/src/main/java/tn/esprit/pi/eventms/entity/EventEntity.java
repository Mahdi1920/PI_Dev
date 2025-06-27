package tn.esprit.pi.eventms.entity;



import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class EventEntity extends BaseEntity {
    String title;
    String image;
    String description;
    LocalDateTime startDate;
    LocalDateTime endDate;
    String location;
    String organizerId;
    String organizerName;
    String organizerEmail;

}
