package tn.starter.shared.common.dto;

public record NotificationDTO(
		String id,
		String recipientUserId,
		String message,
		boolean isRead
) {}
