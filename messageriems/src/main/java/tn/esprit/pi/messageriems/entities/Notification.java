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
@Document(collection = "notifications")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Notification extends BaseEntity {
    @Id
    String id;
    String receiverUserId;
    String senderUserId;
    String message;
    boolean seen;
}
