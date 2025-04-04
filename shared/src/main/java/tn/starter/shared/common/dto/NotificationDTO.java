package tn.starter.shared.common.dto;

public record NotificationDTO(
		String id,
		String receiverUserId,
		String senderUserId,
		String message,
		boolean isRead
) {}
