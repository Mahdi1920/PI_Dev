package tn.esprit.productms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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

    @Positive(message = "Quantity must be positive")
    int quantity;

    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    @NotNull(message = "Produit must not be null")
    Produit produit;

    @ManyToOne
    @JoinColumn(name = "cart_id", nullable = false)
    @NotNull(message = "Cart must not be null")
    Cart cart;
}
