package tn.esprit.pi.sponsorms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.mongo.entities.BaseEntity;
import java.time.LocalDateTime;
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
	LocalDateTime startDate;
	LocalDateTime endDate;
	SponsorsheapDealStatus status ;
	@Transient
	boolean isNew;
}