package tn.esprit.pi.equipems.entity;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.entities.BaseEntity;



@Document(collection = "membres")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MembreEquipeEntity extends BaseEntity {

    String userId;
    String nom;
    Position position;
    boolean isConfirmed;
    String equipeId;
}
