package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.common.utils.KeycloakUtils;

import java.util.List;

import static tn.starter.shared.common.enums.Position.CAPITAINE;

public record EquipeDTO(

        String id,
        @NotNull(message = "Le nom de l'équipe ne peut pas être nul")
        @Size(min = 3, max = 50, message = "Le nom de l'équipe doit contenir entre 3 et 50 caractères")
        String nom,

        @NotNull(message = "La description ne peut pas être nulle")
        @Size(min = 10, max = 200, message = "La description doit contenir entre 10 et 200 caractères")
        String description,

        @NotEmpty(message = "La liste des joueurs ne peut pas être vide")
        List<MembreEquipeDTO> joueurs,

        @NotNull(message = "L'ID de l'administrateur ne peut pas être nul")
        String adminId,
        String imageEquipe,

        StatutEquipe statutEquipe,

        @NotNull(message = "Le type de l'équipe doit être spécifié")
        TypeEquipe typeEquipe

) {
        public EquipeDTO {

                KeycloakUtils keycloakUtils = new KeycloakUtils();

                if (adminId == null) {
                        adminId = keycloakUtils.getCurrentUserId();
                }

                if (statutEquipe == null) {
                        statutEquipe = StatutEquipe.EN_ATTENTE;
                }

                if (joueurs == null || joueurs.isEmpty()) {
                        Position positionCapitaine = getCapitainePositionByEquipeType(typeEquipe);

                        MembreEquipeDTO adminMembre = new MembreEquipeDTO(
                                id,
                                adminId,
                                keycloakUtils.getCurrentUserName(),
                                positionCapitaine,
                                null,
                                Status.ACCEPTED
                        );
                        joueurs = List.of(adminMembre); // création de la liste contenant le joueur admin
                }
        }


        private Position getCapitainePositionByEquipeType(TypeEquipe typeEquipe) {
                switch (typeEquipe) {
                        case FOOTBALL:
                                return Position.CAPITAINE;
                        case HANDBALL:
                                return Position.CAPITAINE_HANDBALL;
                        case BASKETBALL:
                                return Position.CAPITAINE_BASKET;
                        default:
                                throw new IllegalArgumentException("Type d'équipe non pris en charge pour le capitaine : " + typeEquipe);
                }
        }

        }
