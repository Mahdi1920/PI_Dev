package tn.esprit.pi.equipems.entity;



import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;
import java.util.List;

@Document(collection = "equipes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EquipeEntity extends BaseEntity {
    private String nom;
    private String description;
    private List<JoueurEntity> joueurs;
}

