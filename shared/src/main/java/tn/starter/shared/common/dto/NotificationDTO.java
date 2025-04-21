package tn.starter.shared.common.dto;

import jakarta.validation.constraints.*;

public record NotificationDTO(
		String id,
		@NotBlank(message = "Receiver user ID is required")
		String receiverUserId,
		@NotBlank(message = "Sender user ID is required")
		String senderUserId,
		@NotBlank(message = "Message must not be empty")
		@Size(max = 500, message = "Message must be less than 500 characters")
		String message,
		boolean isRead
) {}
