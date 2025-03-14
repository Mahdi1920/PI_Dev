package tn.esprit.pi.messageriems.entities;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "groupChats")
public class GroupChat {
    @Id
    private String id;
    private String groupName;
    private List<String> participants; // Stocke les IDs des Users

    private List<String> messages; // Stocker les messages en texte brut
}
