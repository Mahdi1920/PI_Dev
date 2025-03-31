package tn.starter.shared.common.dto;

import java.time.LocalDate;

public record EventDTO(
		String id,
		String organizerId,
		String organizerName,
		String organizerEmail,
		String title,
		String description,
		LocalDate date,
		String location
) {
}
