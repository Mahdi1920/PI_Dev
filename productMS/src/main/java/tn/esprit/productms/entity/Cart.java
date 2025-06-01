package tn.esprit.productms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @Column(nullable = false)
    @NotNull(message = "User ID must not be blank")
    String userid;
    @NotNull(message = "UserName must not be blank")
    String userName;
    @NotNull(message = "email must not be blank")
    String email;

    @NotNull(message = "Commande status must not be null")
    Boolean commande;

    @NotNull(message = "Facture status must not be null")
    Boolean facture;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    List<LineCart> lineCarts;
}
