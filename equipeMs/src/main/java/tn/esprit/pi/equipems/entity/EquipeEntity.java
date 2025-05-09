package tn.esprit.pi.equipems.entity;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.mongo.entities.BaseEntity;
import java.util.List;

@Document(collection = "equipes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EquipeEntity extends BaseEntity {

     @NotNull(message = "Le nom de l'équipe ne peut pas être nul")
     @Size(min = 3, max = 50, message = "Le nom de l'équipe doit contenir entre 3 et 50 caractères")
     String nom;

     @NotNull(message = "La description ne peut pas être nulle")
     @Size(min = 10, max = 200, message = "La description doit contenir entre 10 et 200 caractères")
     String description;

     @NotEmpty(message = "La liste des joueurs ne peut pas être vide")
     List<JoueurEntity> joueurs;

     @NotNull(message = "L'ID ne peut pas être nul")
     String adminEquipe;
     StatutEquipe statutEquipe = StatutEquipe.EN_ATTENTE;

}
