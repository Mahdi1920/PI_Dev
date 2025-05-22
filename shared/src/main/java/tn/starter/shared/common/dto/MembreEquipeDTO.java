package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotNull;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;

public record MembreEquipeDTO(
        String id,
        @NotNull(message = "l'id membre ne doit pas être null")
        String userId,
        @NotNull(message = "nom membre ne doit pas être null")
        String nom,
        @NotNull(message = "La position doit être spécifiée")
        Position position,
        @NotNull(message = "l'id equipe ne doit pas être null")
        String equipeId,
        Status status

) {


        public boolean isConfirmed() {
                return status == Status.ACCEPTED;
        }
}
