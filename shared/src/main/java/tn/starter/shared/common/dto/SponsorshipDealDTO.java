package tn.starter.shared.common.dto;

import tn.starter.shared.common.enums.Level;
import java.time.LocalDate;
import java.util.List;

public record SponsorshipDealDTO(
		String id,
		String sponsorId,
		String eventId,
		String organizerId,
		Level sponsorshipLevel,
		List<String> benefits,
		String contractDetails,
		LocalDate startDate,
		LocalDate endDate
) {}
