package tn.starter.shared.common.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.starter.shared.common.enumes.AbonnementType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AbonnementDTO(
        Long id,

        @NotBlank(message = "Email cannot be blank")
        String email,

        @NotNull(message = "Start date cannot be null")
        @FutureOrPresent(message = "Start date must be today or in the future")
        LocalDate startDate,

        @NotNull(message = "End date cannot be null")
        @FutureOrPresent(message = "End date must be today or in the future")
        LocalDate endDate,

        @NotNull(message = "Abonnement type cannot be null")
        AbonnementType type,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}