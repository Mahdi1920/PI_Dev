package tn.starter.shared.common.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tn.starter.shared.common.enums.TournoiStatus;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.common.enums.TypeTournoi;

import java.time.LocalDateTime;
import java.util.List;

public record TournoiDTO(
        Long id,

        @NotNull(message = "Le type de tournoi est obligatoire")
        TypeTournoi typeTournoi,
        @NotNull(message = "Le nom du tournoi est obligatoire")
        @Size(min = 3, message = "Le nom du tournoi doit contenir au moins 3 caractères")
        String nom,        @NotNull(message = "La date de début est obligatoire")
        @Future(message = "La date de début doit être dans le futur")
        LocalDateTime startDate,
        TournoiStatus statut,
        @Min(value = 2, message = "Le tournoi doit avoir au moins 2 équipes")
        Long nombreEquipes,
        @NotNull(message = "La date de fin est obligatoire")
        @Future(message = "La date de fin doit être dans le futur")
        LocalDateTime endDate,
        List<MatchDTO> matchs,
        TypeEquipe typeEquipe


) {}

