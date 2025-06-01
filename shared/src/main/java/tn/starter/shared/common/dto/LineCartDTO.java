package tn.starter.shared.common.dto;

import jakarta.validation.constraints.*;

public record LineCartDTO(

        Long id,

        @Positive(message = "Quantity must be positive and greater than zero")
        int quantity,

        @NotNull(message = "Produit ID must not be null")
        Long produitId,

        @NotNull(message = "Cart ID must not be null")
        Long cartId

) {}
