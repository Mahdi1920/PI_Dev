package tn.starter.shared.common.dto;

public record EventSponsorshipDTO(
		String id,
		String eventId,
		String sponsorId,
		String dealId,
		double amount
) {}
