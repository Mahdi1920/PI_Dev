package tn.starter.shared.common.dto;

import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import java.time.LocalDateTime;
import java.util.List;

public record SponsorshipDealDTO(
		String id,
		String eventId,
		String sponsorId,
		String sponsorName,
		String sponsorEmail,
		Level sponsorshipLevel,
		List<String> benefits,
		String contractDetails,
		double amount,
		boolean paymentStatus,
		LocalDateTime startDate,
		LocalDateTime endDate,
		LocalDateTime createdAt,
		LocalDateTime updatedAt,
		SponsorsheapDealStatus status
) {}
