package tn.esprit.pi.sponsorms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.time.LocalDate;

@Document(collection = "events")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Event extends BaseEntity {
	String title;
	String description;
	LocalDate date;
	String location;

	// Organizer details (from Keycloak)
	String organizerId;     // 🔹 Keycloak user ID of the organizer
	String organizerName;   // 🔹 Organizer's full name
	String organizerEmail;  // 🔹 Organizer's email
}
