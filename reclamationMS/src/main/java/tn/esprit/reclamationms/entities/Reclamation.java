package tn.esprit.reclamationms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

@Document(collection = "reclamation")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Reclamation extends BaseEntity {
    String userid;
    String content;
}
