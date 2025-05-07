package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotNull;
import tn.starter.shared.common.enums.Status;

public record InvitationDTO(
        @NotNull(message = "L'ID de l'expéditeur ne peut pas être nul") String senderId,
        @NotNull(message = "L'ID du destinataire ne peut pas être nul") String receiverId,
        @NotNull(message = "L'ID de l'équipe ne peut pas être nul") String teamId,
        @NotNull(message = "Le statut ne peut pas être nul") Status status
) {
}
