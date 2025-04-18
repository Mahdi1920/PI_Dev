package tn.esprit.productms.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LineCart extends BaseEntity {

    int quantity;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    Produit produit;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    Cart cart;
}
