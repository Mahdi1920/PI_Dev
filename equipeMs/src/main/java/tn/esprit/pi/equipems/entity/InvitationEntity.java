package tn.esprit.pi.equipems.entity;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.entities.BaseEntity;

import java.time.LocalDateTime;

@Document(collection = "invitations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class InvitationEntity extends BaseEntity {



    String equipeId;
    String joueurId;
    Status status = Status.PENDING;
    Position position;
    private LocalDateTime requestDate;
    String joueurNom;
    String equipeNom;



}
