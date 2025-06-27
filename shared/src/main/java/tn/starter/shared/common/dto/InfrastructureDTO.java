package tn.starter.shared.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record InfrastructureDTO(
        Long id,

        @NotBlank(message = "Name cannot be blank")
        String nom,

        @NotBlank(message = "Type cannot be blank")
        String type,

        @NotBlank(message = "Location cannot be blank")
        String localisation,

        @NotNull(message = "Availability status cannot be null")
        Boolean disponible,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}