package tn.esprit.pi.equipems.entity;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.entities.BaseEntity;

@Document(collection = "invitations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class InvitationEntity extends BaseEntity {

    @NotNull(message = "L'ID de l'expéditeur ne peut pas être nul")
    String senderId;

    @NotNull(message = "L'ID du destinataire ne peut pas être nul")
    String receiverId;

    @NotNull(message = "L'ID de l'équipe ne peut pas être nul")
    String teamId;

    @NotNull(message = "Le statut ne peut pas être nul")
    Status status = Status.PENDING;
}
