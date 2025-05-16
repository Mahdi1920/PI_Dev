package tn.esprit.pi.sponsorms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import tn.starter.shared.mongo.entities.BaseEntity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
	//TypeEvenemnt type;(conference, running, ...)
	String description;
	LocalDateTime startDate;
	LocalDateTime endDate;
	String location;
	String organizerId;
	String organizerName;
	String organizerEmail;
	boolean sponsorship = false;
	List<String> sponsors = new ArrayList<>();
}
