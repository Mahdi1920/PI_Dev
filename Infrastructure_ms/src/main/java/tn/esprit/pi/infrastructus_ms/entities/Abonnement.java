package tn.esprit.pi.infrastructus_ms.entities;

import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.common.enumes.AbonnementType;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Abonnement extends BaseEntity {
    String userId;
    LocalDate startDate;
    LocalDate endDate;
    AbonnementType type;
}
