package tn.starter.shared.common.dto;

import tn.starter.shared.common.enums.Status;

import java.time.LocalDateTime;

public record InvitationDTO(String senderId,
                            String receiverId,
                            String teamId, Status status
                            ) {
}
