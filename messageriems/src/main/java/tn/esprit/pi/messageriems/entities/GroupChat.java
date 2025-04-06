package tn.esprit.pi.messageriems.entities;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.util.ArrayList;
import java.util.List;
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Document(collection = "groupChats")
public class GroupChat extends BaseEntity {
    @Id
     String id;
     String groupName;
    //private List<String> Participants; // Stocke les IDs des Users
    List<String> messages; // Stocker les messages en texte brut
    boolean active = true;
    
    List<String> participants = new ArrayList<>();  // Liste des IDs des participants
    public List<String> getParticipants() {
        return participants; }

}
