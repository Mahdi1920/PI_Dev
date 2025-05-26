package tn.starter.shared.common.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record EventDTO(
        Long id,

        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100, message = "Le titre ne doit pas dépasser 100 caractères")
        String title,

        @Size(max = 255, message = "L’URL de l’image est trop longue")
        String image,

        @Size(max = 1000, message = "La description est trop longue")
        String description,

        @NotNull(message = "La date de début est obligatoire")
        @FutureOrPresent(message = "La date de début doit être aujourd'hui ou dans le futur")
        LocalDateTime startDate,

        @NotNull(message = "La date de fin est obligatoire")
        @Future(message = "La date de fin doit être dans le futur")
        LocalDateTime endDate,

        @NotBlank(message = "Le lieu est obligatoire")
        @Size(max = 255, message = "Le lieu ne doit pas dépasser 255 caractères")
        String location,

        @NotBlank(message = "L’identifiant de l’organisateur est requis")
        String organizerId,

        @NotBlank(message = "Le nom de l’organisateur est requis")
        String organizerName,

        @NotBlank(message = "L’email de l’organisateur est requis")
        @Email(message = "L’email de l’organisateur n’est pas valide")
        String organizerEmail
) {}
