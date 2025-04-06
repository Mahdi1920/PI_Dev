package tn.esprit.pi.forumms.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Poste extends BaseEntity {

    String title;
    String content;

    @OneToMany(mappedBy = "poste", cascade = CascadeType.ALL)
   List<Commentaire> commentaires = new ArrayList<>();

   /* @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;  // L'utilisateur qui a créé le post */
}
