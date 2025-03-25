package tn.starter.shared.common.dto;

import lombok.Builder;
import java.io.Serializable;

@Builder
public record SponsoringDTO(
		String sponsorId,
		long eventId,
		Double amount,
		Double duration) implements Serializable {
}
