package tn.esprit.pi.eventms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.eventms.FeignClient.EquipeClient;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.entity.TournoiEntity;
import tn.esprit.pi.eventms.repository.MatchRepository;
import tn.esprit.pi.eventms.repository.TournoiRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.TournoiStatus;
import tn.starter.shared.common.enums.TypeTournoi;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
import tn.starter.shared.common.dto.TournoiDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TournoiServiceImp extends IGenericServiceImpl<TournoiDTO, TournoiEntity, Long> implements TournoiService {

    private final TournoiRepository tournoiRepository;
    private final EquipeClient equipeClient;
    private final MatchRepository matchRepository;

    @Override
    public TournoiDTO add(TournoiDTO tournoiDTO) {
        LocalDateTime now = LocalDateTime.now();

        if (tournoiDTO.startDate() == null) {
            throw new IllegalArgumentException("La date de début du tournoi est obligatoire.");
        }

        LocalDate tournoiDate = tournoiDTO.startDate().toLocalDate();
        LocalDate nowDate = now.toLocalDate();

        if (tournoiDate.isBefore(nowDate)) {
            throw new IllegalArgumentException("La date de début du tournoi doit être aujourd'hui ou dans le futur.");
        }

        TypeTournoi typeTournoi = tournoiDTO.typeTournoi() == null ? TypeTournoi.ELIMINATION_DIRECTE : tournoiDTO.typeTournoi();
        int nombreEquipes = (tournoiDTO.nombreEquipes() == null || tournoiDTO.nombreEquipes() < 2) ? 2 : tournoiDTO.nombreEquipes().intValue();

        TournoiStatus statut;
        if (tournoiDTO.startDate().isAfter(now)) {
            statut = TournoiStatus.A_VENIR;
        } else if (tournoiDTO.startDate().toLocalDate().isEqual(now.toLocalDate())) {
            statut = TournoiStatus.EN_COURS;
        } else {
            statut = TournoiStatus.TERMINE;
        }

        if (typeTournoi == TypeTournoi.AMICAL) {
            nombreEquipes = 2;
        }

        TournoiEntity tournoiEntity = new TournoiEntity();
        tournoiEntity.setNom(tournoiDTO.nom());
        tournoiEntity.setTypeTournoi(typeTournoi);
        tournoiEntity.setNombreEquipes((long) nombreEquipes);
        tournoiEntity.setStartDate(tournoiDTO.startDate());
        tournoiEntity.setStatut(statut);
        tournoiEntity.setTypeEquipe(tournoiDTO.typeEquipe());

        // Fix : toujours définir endDate (jamais null)
        if (tournoiDTO.endDate() != null) {
            tournoiEntity.setEndDate(tournoiDTO.endDate());
        } else {
            tournoiEntity.setEndDate(tournoiEntity.getStartDate().plusDays(7));
        }

        try {
            tournoiEntity = tournoiRepository.save(tournoiEntity);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'enregistrement du tournoi: " + e.getMessage());
        }

        return new TournoiDTO(
                tournoiEntity.getId(),
                tournoiEntity.getTypeTournoi(),
                tournoiEntity.getNom(),
                tournoiEntity.getStartDate(),
                tournoiEntity.getStatut(),
                tournoiEntity.getNombreEquipes(),
                tournoiEntity.getEndDate(),
                Collections.emptyList(),
                tournoiEntity.getTypeEquipe()
        );
    }

    public void generateMatchesForTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        TypeTournoi type = tournoi.getTypeTournoi();

        if (type == TypeTournoi.AMICAL) {
            throw new IllegalArgumentException("Les matchs AMICAL doivent être créés manuellement.");
        }

        List<EquipeDTO> equipes = equipeClient.getEquipesCompletesByType(tournoi.getTypeEquipe().name());

        if (equipes.size() < tournoi.getNombreEquipes()) {
            throw new IllegalArgumentException("Nombre d’équipes insuffisant pour le type " + tournoi.getTypeEquipe());
        }

        Collections.shuffle(equipes);
        equipes = equipes.subList(0, tournoi.getNombreEquipes().intValue());
        Collections.shuffle(equipes);

        List<MatchEntity> matchs = switch (type) {
            case ELIMINATION_DIRECTE -> createEliminationDirecte(equipes, tournoi);
            case DOUBLE_ELIMINATION -> createDoubleElimination(equipes, tournoi);
            case ROUND_ROBIN -> createRoundRobin(equipes, tournoi);
            case POULES -> createPoules(equipes, tournoi);
            case CHAMPIONNAT -> createChampionnat(equipes, tournoi);
            default -> throw new UnsupportedOperationException("Type de tournoi non pris en charge");
        };

        matchRepository.saveAll(matchs);
    }

    private List<MatchEntity> createEliminationDirecte(List<EquipeDTO> equipes, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();
        int matchCount = 1;
        for (int i = 0; i < equipes.size(); i += 2) {
            matchs.add(buildMatch("ED-M" + matchCount++, equipes.get(i), equipes.get(i + 1), tournoi));
        }
        return matchs;
    }

    private List<MatchEntity> createDoubleElimination(List<EquipeDTO> equipes, TournoiEntity tournoi) {
        return createEliminationDirecte(equipes, tournoi); // Simplification pour le moment
    }

    private List<MatchEntity> createRoundRobin(List<EquipeDTO> equipes, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();
        int matchCount = 1;
        for (int i = 0; i < equipes.size(); i++) {
            for (int j = i + 1; j < equipes.size(); j++) {
                matchs.add(buildMatch("RR-M" + matchCount++, equipes.get(i), equipes.get(j), tournoi));
            }
        }
        return matchs;
    }

    private List<MatchEntity> createChampionnat(List<EquipeDTO> equipes, TournoiEntity tournoi) {
        return createRoundRobin(equipes, tournoi); // Même logique que round robin
    }

    private List<MatchEntity> createPoules(List<EquipeDTO> equipes, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();
        int matchCount = 1;
        int pouleSize = 4;
        int pouleNumber = 1;

        for (int i = 0; i < equipes.size(); i += pouleSize) {
            List<EquipeDTO> poule = equipes.subList(i, Math.min(i + pouleSize, equipes.size()));
            for (int j = 0; j < poule.size(); j++) {
                for (int k = j + 1; k < poule.size(); k++) {
                    matchs.add(buildMatch("P" + pouleNumber + "-M" + matchCount++, poule.get(j), poule.get(k), tournoi));
                }
            }
            pouleNumber++;
        }
        return matchs;
    }

    private String generateRandomScore() {
        int scoreA = (int)(Math.random() * 5);
        int scoreB = (int)(Math.random() * 5);
        return scoreA + " - " + scoreB;
    }

    private MatchEntity buildMatch(String label, EquipeDTO equipeA, EquipeDTO equipeB, TournoiEntity tournoi) {
        return MatchEntity.builder()
                .label(label)
                .equipeAId(equipeA.id())
                .equipeBId(equipeB.id())
                .score("non défini")  // Score par défaut
                .tournoi(tournoi)
                .build();
    }


    @Transactional
    public void generateScoresForTournoi(Long tournoiId) {
        List<MatchEntity> matchs = matchRepository.findByTournoiId(tournoiId);
        for (MatchEntity match : matchs) {
            match.setScore(generateRandomScore());
        }
        matchRepository.saveAll(matchs);
    }


    public void startTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        tournoi.setStatut(TournoiStatus.EN_COURS);
        tournoiRepository.save(tournoi);

        // Générer les scores au démarrage
        generateScoresForTournoi(tournoiId);
    }
    public void terminateTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));
        tournoi.setStatut(TournoiStatus.TERMINE);
        tournoiRepository.save(tournoi);
    }

    @Scheduled(cron = "0 0 0 * * ?") // Tous les jours à minuit
    @Transactional
    public void updateTournoiStatuses() {
        LocalDateTime now = LocalDateTime.now();
        List<TournoiEntity> tournois = tournoiRepository.findAll();

        for (TournoiEntity tournoi : tournois) {
            TournoiStatus oldStatus = tournoi.getStatut();
            TournoiStatus newStatus;

            if (tournoi.getStartDate().isAfter(now)) {
                newStatus = TournoiStatus.A_VENIR;
            } else if (tournoi.getStartDate().toLocalDate().isEqual(now.toLocalDate())) {
                newStatus = TournoiStatus.EN_COURS;
            } else {
                newStatus = TournoiStatus.TERMINE;
            }

            if (oldStatus != newStatus) {
                tournoi.setStatut(newStatus);
                tournoiRepository.save(tournoi);
            }
        }
    }
}
