package tn.starter.shared.common.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record MatchDTO(
        Long id,

        @NotNull(message = "Le label du match est obligatoire")
        String label,

        @NotNull(message = "L'ID de l'équipe A est obligatoire")
        String equipeAId,

        @NotNull(message = "L'ID de l'équipe B est obligatoire")
        String equipeBId,

        @NotNull(message = "La date du match est obligatoire")
        @Future(message = "La date doit être dans le futur")
        LocalDateTime dateMatch,

        String score,

        @NotNull(message = "L'ID du tournoi est obligatoire")
        Long tournoiId

) {}
