package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.common.utils.KeycloakUtils;

public record EquipeDTO(

        String id,

        @NotNull(message = "Le nom de l'équipe ne peut pas être nul")
        @Size(min = 3, max = 50, message = "Le nom de l'équipe doit contenir entre 3 et 50 caractères")
        String nom,

        @NotNull(message = "La description ne peut pas être nulle")
        @Size(min = 10, max = 200, message = "La description doit contenir entre 10 et 200 caractères")
        String description,

        @NotNull(message = "L'ID de l'administrateur ne peut pas être nul")
        String adminId,

        String imageEquipe,

        StatutEquipe statutEquipe,

        @NotNull(message = "Le type de l'équipe doit être spécifié")
        TypeEquipe typeEquipe

) {
        public EquipeDTO {
                KeycloakUtils keycloakUtils = new KeycloakUtils();

                // Si adminId non fourni, on utilise l'utilisateur connecté
                if (adminId == null) {
                        adminId = keycloakUtils.getCurrentUserId();
                }

                // Si le statut est null, on le met par défaut
                if (statutEquipe == null) {
                        statutEquipe = StatutEquipe.EN_ATTENTE;
                }
        }
}
