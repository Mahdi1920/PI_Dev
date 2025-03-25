package tn.esprit.pi.sponsoringms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.time.LocalDate;

@Document(collection = "sponsoring")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Evenement extends BaseEntity {
	String name;
	String description;
	LocalDate date;
	LocalDate startDate;
	LocalDate endDate;
}
