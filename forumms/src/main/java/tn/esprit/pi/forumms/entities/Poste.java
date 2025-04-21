package tn.esprit.pi.forumms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Builder
@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Poste extends BaseEntity{

    String title;
    String content;
    String user;
    @OneToMany(mappedBy = "poste", cascade = CascadeType.ALL)
    List<Commentaire> commentaires = new ArrayList<>();


   /* @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;  // L'utilisateur qui a créé le post */
}
