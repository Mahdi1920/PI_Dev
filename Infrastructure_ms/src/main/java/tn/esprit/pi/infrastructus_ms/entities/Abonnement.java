package tn.esprit.pi.infrastructus_ms.entities;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.common.enumes.AbonnementType;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Abonnement extends BaseEntity {
    String userId;
    LocalDate startDate;
    LocalDate endDate;
    AbonnementType type;
    boolean active;
}
