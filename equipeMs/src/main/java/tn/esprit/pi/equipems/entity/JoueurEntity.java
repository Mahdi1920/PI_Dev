package tn.esprit.pi.equipems.entity;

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
     String nom;
     int age;
     Position position;
}
