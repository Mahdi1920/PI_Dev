package tn.starter.shared.common.dto;
import tn.starter.shared.common.enums.Category;
import jakarta.validation.constraints.*;

public record ProduitDTO(
        Long id,

        @NotBlank(message = "Product name must not be blank")
        String nom,

        @NotNull(message = "Price must not be null")
        @Positive(message = "Price must be positive")
        Double prix,

        @Size(max = 500, message = "Description must be at most 500 characters")
        String description,

        @Min(value = 0, message = "Stock cannot be negative")
        int stock,

        @NotNull(message = "Category must not be null")
        Category category
) {}
