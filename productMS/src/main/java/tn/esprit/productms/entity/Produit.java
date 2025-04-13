package tn.esprit.productms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

import tn.starter.shared.common.enums.Category;
import tn.starter.shared.jpa.entities.BaseEntity;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Produit extends BaseEntity {
     String nom;
     Double prix;
     String description;
    @Enumerated(EnumType.STRING)
    Category category;
}
