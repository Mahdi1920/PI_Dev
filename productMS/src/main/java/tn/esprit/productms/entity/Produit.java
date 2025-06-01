package tn.esprit.productms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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

    @NotBlank(message = "Product name must not be blank")
    String nom;

    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be positive")
    Double prix;

    @Size(max = 500, message = "Description must be at most 500 characters")
    String description;

    @Min(value = 0, message = "Stock cannot be negative")
    int stock;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Category must not be null")
    Category category;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    List<LineCart> lineCarts;
}
