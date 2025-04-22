package tn.esprit.productms.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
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
public class Cart extends BaseEntity {
    Long user_id;
    Boolean commande;
    Boolean facture;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    List<LineCart> lineCarts;
}
