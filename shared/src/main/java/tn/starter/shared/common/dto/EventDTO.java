package tn.starter.shared.common.dto;

import java.time.LocalDate;
import java.util.List;

public record EventDTO(
		String id,
		String title,
		String description,
		LocalDate startDate,
		LocalDate endDate,
		String location,
		String organizerId,
		String organizerName,
		String organizerEmail,
		boolean sponsorship,
		List<String> sponsors

) {
}
