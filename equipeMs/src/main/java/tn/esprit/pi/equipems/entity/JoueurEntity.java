package tn.esprit.pi.equipems.entity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.entities.BaseEntity;


@Document(collection = "joueurs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class JoueurEntity extends BaseEntity {

     @NotNull(message = "Le nom ne peut pas être nul")
     @Size(min = 3, max = 50, message = "Le nom doit contenir entre 3 et 50 caractères")
     String nom;

     @Min(value = 18, message = "L'âge du joueur doit être d'au moins 18 ans")
     @Max(value = 80, message = "L'âge ne peut pas dépasser 80 ans")
     int age;

     @NotNull(message = "La position ne peut pas être nulle")
     Position position;
     String equipeId;

}
