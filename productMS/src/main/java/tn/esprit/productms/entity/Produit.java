package tn.esprit.productms.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.common.enums.Category;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.util.List;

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
    int stock;

    @Enumerated(EnumType.STRING)
    Category category;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    List<LineCart> lineCarts;
}
