
package tn.esprit.pi.infrastructus_ms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;


import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Infrastructure extends BaseEntity {

    @NotBlank(message = "Infrastructure name is required")
    @Size(min = 2, max = 100, message = "Infrastructure name must be between 2 and 100 characters")
    String nom;

    @NotBlank(message = "Infrastructure type is required")
    String type;

    @NotBlank(message = "Location is required")
    String localisation;

    @NotNull(message = "Availability status is required")
    Boolean disponible;

    @OneToMany(mappedBy = "infrastructure", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // pour éviter les boucles infinies lors de la sérialisation
    List<Reservation> listeReservation = new ArrayList<>();
}