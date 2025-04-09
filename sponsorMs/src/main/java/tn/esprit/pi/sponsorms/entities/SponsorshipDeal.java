package tn.esprit.pi.sponsorms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.mongo.entities.BaseEntity;
import java.time.LocalDate;
import java.util.List;

@Document(collection = "sponsorship_deals")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SponsorshipDeal extends BaseEntity {
	String sponsorId;
	String eventId;
	Level sponsorshipLevel;
	List<String> benefits;
	String contractDetails;
	double amount;
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	LocalDate startDate;
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	LocalDate endDate;
	boolean status = false;
}
