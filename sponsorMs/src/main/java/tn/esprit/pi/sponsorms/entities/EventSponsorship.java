package tn.esprit.pi.sponsorms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
@Document(collection = "event_sponsorships")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EventSponsorship extends BaseEntity {
	String eventId;
	String sponsorId;
	String dealId;
	double amount;
}
