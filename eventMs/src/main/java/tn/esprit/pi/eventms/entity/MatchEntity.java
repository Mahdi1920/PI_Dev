package tn.esprit.pi.eventms.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.time.LocalDateTime;



@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MatchEntity extends BaseEntity {
    String label;

    String equipeAId;

    String equipeBId;

    LocalDateTime dateMatch;

    String score;

    @ManyToOne
    @JoinColumn(name = "tournoi_id")
    @JsonIgnoreProperties("matchs")  // Ignore la propriété "matchs" du tournoi pour éviter la boucle infinie

    TournoiEntity tournoi;
}

