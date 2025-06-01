package tn.starter.shared.common.dto;

public record NotificationDTO(String receiverUserId, String senderUserId , String message, boolean seen) {
}
