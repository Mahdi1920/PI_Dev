package tn.esprit.pi.sponsorms.entities;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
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

	@NotBlank(message = "Event ID cannot be blank")
	String eventId;

	//@NotBlank(message = "Sponsor ID cannot be blank")
	String sponsorId;

	//@NotBlank(message = "Sponsor name cannot be blank")
	//@Size(min = 2, max = 100, message = "Sponsor name must be between 2 and 100 characters")
	String sponsorName;

	//@Email(message = "Sponsor email must be a valid email address")
	//@NotBlank(message = "Sponsor email cannot be blank")
	String sponsorEmail;

	@NotNull(message = "Sponsorship level cannot be null")
	Level sponsorshipLevel;

	//@NotEmpty(message = "Benefits cannot be empty")
	List<String> benefits;

	@NotBlank(message = "Contract details cannot be blank")
	String contractDetails;

	@Min(value = 0, message = "Amount must be greater than or equal to 0")
	double amount;

	@NotNull(message = "Start date cannot be null")
	@FutureOrPresent(message = "Start date must be in the present or future")
	LocalDateTime startDate;

	@NotNull(message = "End date cannot be null")
	@FutureOrPresent(message = "End date must be in the future")
	LocalDateTime endDate;

	//@NotNull(message = "Status cannot be null")
	SponsorsheapDealStatus status;

	boolean discount;
	@Transient
	boolean isNew;
}