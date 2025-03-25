package tn.esprit.pi.sponsoringms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

@Document(collection = "evenement")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Sponsoring extends BaseEntity {
	Double amount;
	Double duration;
	String sponsorId;
	String eventId;
}
