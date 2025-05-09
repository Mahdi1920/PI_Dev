package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

import tn.starter.shared.common.dto.JoueurDTO;
import lombok.Builder;
import tn.starter.shared.common.enums.StatutEquipe;

@Builder(toBuilder = true)
public record EquipeDTO(


        String id,
        @NotNull(message = "Le nom de l'équipe ne peut pas être nul")
        @Size(min = 3, max = 50, message = "Le nom de l'équipe doit contenir entre 3 et 50 caractères")
        String nom,

        @NotNull(message = "La description ne peut pas être nulle")
        @Size(min = 10, max = 200, message = "La description doit contenir entre 10 et 200 caractères")
        String description,

        @NotEmpty(message = "La liste des joueurs ne peut pas être vide")
        List<JoueurDTO> joueurs,
        @NotNull(message = "L'ID ne peut pas être nul")
        String adminEquipe,
        StatutEquipe statutEquipe // Pas besoin de valeur par défaut ici

) {

        public EquipeDTO {
                // Si le statutEquipe est null, initialiser avec la valeur par défaut
                if (statutEquipe == null) {
                        statutEquipe = StatutEquipe.EN_ATTENTE;
                }
        }

}
