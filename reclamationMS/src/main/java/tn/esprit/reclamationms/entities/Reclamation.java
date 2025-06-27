package tn.esprit.reclamationms.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;
import jakarta.validation.constraints.NotNull;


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
    String username;
    @NotNull(message = "Sponsorship level cannot be null")
    String content;
}
