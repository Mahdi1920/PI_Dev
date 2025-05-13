package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotNull;
import tn.starter.shared.common.enums.Status;

public record InvitationDTO(
        @NotNull(message = "L'ID de l'équipe ne peut pas être nul") String equipeId,
        @NotNull(message = "L'ID du joueur ne peut pas être nul") String joueurId,
        @NotNull(message = "Le statut ne peut pas être nul") Status status
) {
}
