package tn.esprit.pi.eventms.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.TournoiStatus;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.common.enums.TypeTournoi;
import tn.starter.shared.jpa.entities.BaseEntity;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TournoiEntity extends BaseEntity  {
    TypeTournoi typeTournoi;
    LocalDateTime startDate;
    LocalDateTime endDate;
    String nom;
         TournoiStatus statut;
    Long nombreEquipes;
    @OneToMany(mappedBy = "tournoi", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("tournoi") // Ignore la propriété "tournoi" dans chaque match pour éviter la boucle infinie

    List<MatchEntity> matchs;
    TypeEquipe typeEquipe;



}
