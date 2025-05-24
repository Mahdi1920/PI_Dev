package tn.esprit.pi.equipems.entity;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "equipes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EquipeEntity extends BaseEntity {


     String nom;

     String description;

   

     String adminId;
     String imageEquipe;

     StatutEquipe statutEquipe;

     TypeEquipe typeEquipe;

}
