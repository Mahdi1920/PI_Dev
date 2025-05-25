package tn.esprit.pi.infrastructus_ms.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationDto(
        Long id,

        @NotNull(message = "Start date cannot be null")
        @FutureOrPresent(message = "Start date must be today or in the future")
        LocalDate startDate,

        @NotNull(message = "End date cannot be null")
        @FutureOrPresent(message = "End date must be today or in the future")
        LocalDate endDate,

        LocalDateTime reservationDate,

        @NotBlank(message = "Status cannot be blank")
        String status,

        @NotBlank(message = "User ID cannot be blank")
        String userId,

        @NotNull(message = "Infrastructure ID cannot be null")
        Long infrastructureId,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}