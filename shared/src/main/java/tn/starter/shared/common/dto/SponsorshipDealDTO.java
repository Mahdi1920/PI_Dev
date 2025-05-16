package tn.starter.shared.common.dto;

import jakarta.validation.constraints.*;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;

import java.time.LocalDateTime;
import java.util.List;

public record SponsorshipDealDTO(
		String id,
		@NotBlank(message = "Event ID is required")
		String eventId,

		//@NotBlank(message = "Sponsor ID is required")
		String sponsorId,

		//@NotBlank(message = "Sponsor name is required")
		//@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
		String sponsorName,

		//@NotBlank(message = "Email is required")
		//@Email(message = "Email should be valid")
		String sponsorEmail,

		@NotNull(message = "Sponsorship level is required")
		Level sponsorshipLevel,

		//@NotNull(message = "Benefits list is required")
		//@Size(min = 1, message = "At least one benefit must be provided")
		List<String> benefits,

		@NotBlank(message = "Contract details are required")
		String contractDetails,

		@Positive(message = "Amount must be greater than 0")
		double amount,

		boolean paymentStatus,

		@FutureOrPresent(message = "Start date must be in the present or future")
		LocalDateTime startDate,

		@FutureOrPresent(message = "End date must be in the present or future")
		LocalDateTime endDate,

		LocalDateTime createdAt,
		LocalDateTime updatedAt,

		//@NotNull(message = "Deal status is required")
		SponsorsheapDealStatus status,
		boolean discount
) {
}
