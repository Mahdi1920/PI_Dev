package tn.starter.shared.common.dto;

import java.io.Serializable;

public record SponsoringDTO(
		Double amount,
		Double duration,
		String sponsorId,
		String eventId) implements Serializable {
}
