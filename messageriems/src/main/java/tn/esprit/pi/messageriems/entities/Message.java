package tn.esprit.pi.messageriems.entities;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Document(collection = "messages")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Message extends BaseEntity {

    @Id
    String id;

    String texte;
    String senderId;
    String receiverId;
    boolean seen;
}



/*package tn.esprit.pi.messageriems.entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Message extends BaseEntity {

    String texte;
// changer message a MONGO OU RENDRE LES AUTRES SQL
   /* @ManyToOne
    private User sender;

    @ManyToOne
    private User receiver; /
} */