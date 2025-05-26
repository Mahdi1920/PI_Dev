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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TournoiServiceImp extends IGenericServiceImpl<TournoiDTO, TournoiEntity, Long> implements TournoiService {

    private final TournoiRepository tournoiRepository;
    private final EquipeClient equipeClient;
    private final MatchRepository matchRepository;

    @Override
    public TournoiDTO add(TournoiDTO tournoiDTO) {
        LocalDateTime now = LocalDateTime.now();

        // Valide que la date n’est pas dans le passé (tu peux adapter si tu veux autoriser le présent)
        if (tournoiDTO.startDate().isBefore(now)) {
            throw new IllegalArgumentException("La date de début du tournoi doit être dans le futur ou maintenant.");
        }

        // TypeTournoi par défaut : TOURNOI si null
        TypeTournoi typeTournoi = tournoiDTO.typeTournoi() == null ? TypeTournoi.TOURNOI : tournoiDTO.typeTournoi();

        // Nombre d’équipes par défaut
        int nombreEquipes = (tournoiDTO.nombreEquipes() == null || tournoiDTO.nombreEquipes() < 2) ? 2 : tournoiDTO.nombreEquipes().intValue();

        // Calcul du statut selon la date
        TournoiStatus statut;
        if (tournoiDTO.startDate().isAfter(now)) {
            statut = TournoiStatus.A_VENIR;
        } else if (tournoiDTO.startDate().toLocalDate().isEqual(now.toLocalDate())) {
            statut = TournoiStatus.EN_COURS;
        } else {
            statut = TournoiStatus.TERMINE;
        }

        // AMICAL : tu peux forcer nombreEquipes = 2 par exemple
        if (typeTournoi == TypeTournoi.AMICAL) {
            nombreEquipes = 2;
        }

        // Création de l’entité
        TournoiEntity tournoiEntity = new TournoiEntity();
        tournoiEntity.setNom(tournoiDTO.nom());
        tournoiEntity.setTypeTournoi(typeTournoi);
        tournoiEntity.setNombreEquipes(Long.valueOf(nombreEquipes));
        tournoiEntity.setStartDate(tournoiDTO.startDate());
        tournoiEntity.setStatut(statut);

        tournoiEntity = tournoiRepository.save(tournoiEntity);

        return new TournoiDTO(
                tournoiEntity.getId(),
                tournoiEntity.getTypeTournoi(),
                tournoiEntity.getNom(),
                tournoiEntity.getStartDate(),
                tournoiEntity.getStatut(),
                tournoiEntity.getNombreEquipes(),
                tournoiEntity.getEndDate() != null ? tournoiEntity.getEndDate() : tournoiEntity.getStartDate().plusDays(7),
                Collections.emptyList()
        );
    }

    public void generateMatchesForTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        if (tournoi.getTypeTournoi() == TypeTournoi.AMICAL) {
            throw new IllegalArgumentException("Les matchs AMICAL doivent être créés manuellement.");
        }

        List<EquipeDTO> equipes = equipeClient.getAllEquipes()
                .stream()
                .limit(tournoi.getNombreEquipes())
                .collect(Collectors.toList());

        if (equipes.size() < tournoi.getNombreEquipes()) {
            throw new IllegalArgumentException("Nombre d’équipes insuffisant");
        }

        Collections.shuffle(equipes); // Mélanger les équipes pour hasard

        List<MatchEntity> matchs;

        Long nombreEquipes = tournoi.getNombreEquipes();

        if (nombreEquipes == 4L) {
            matchs = createMatchesFor4Equipes(equipes, tournoi);
        } else if (nombreEquipes == 8L) {
            matchs = createMatchesFor8Equipes(equipes, tournoi);
        } else if (nombreEquipes == 16L) {
            matchs = createMatchesFor16Equipes(equipes, tournoi);
        } else {
            throw new UnsupportedOperationException("Format non pris en charge");
        }

        matchRepository.saveAll(matchs);
    }

    private List<MatchEntity> createMatchesFor4Equipes(List<EquipeDTO> eq, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();

        matchs.add(buildMatch("J1-M1", eq.get(0), eq.get(3), tournoi));
        matchs.add(buildMatch("J1-M2", eq.get(2), eq.get(1), tournoi));
        matchs.add(buildMatch("J2-M1", eq.get(2), eq.get(3), tournoi));
        matchs.add(buildMatch("J2-M2", eq.get(0), eq.get(1), tournoi));
        matchs.add(buildMatch("J3-M1", eq.get(1), eq.get(3), tournoi));
        matchs.add(buildMatch("J3-M2", eq.get(2), eq.get(0), tournoi));

        return matchs;
    }

    private List<MatchEntity> createMatchesFor8Equipes(List<EquipeDTO> eq, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();

        matchs.add(buildMatch("1/4-M1", eq.get(0), eq.get(1), tournoi));
        matchs.add(buildMatch("1/4-M2", eq.get(2), eq.get(3), tournoi));
        matchs.add(buildMatch("1/4-M3", eq.get(4), eq.get(5), tournoi));
        matchs.add(buildMatch("1/4-M4", eq.get(6), eq.get(7), tournoi));

        return matchs;
    }

    private List<MatchEntity> createMatchesFor16Equipes(List<EquipeDTO> eq, TournoiEntity tournoi) {
        List<MatchEntity> matchs = new ArrayList<>();

        matchs.add(buildMatch("8e-M1", eq.get(0), eq.get(1), tournoi));
        matchs.add(buildMatch("8e-M2", eq.get(2), eq.get(3), tournoi));
        matchs.add(buildMatch("8e-M3", eq.get(4), eq.get(5), tournoi));
        matchs.add(buildMatch("8e-M4", eq.get(6), eq.get(7), tournoi));
        matchs.add(buildMatch("8e-M5", eq.get(8), eq.get(9), tournoi));
        matchs.add(buildMatch("8e-M6", eq.get(10), eq.get(11), tournoi));
        matchs.add(buildMatch("8e-M7", eq.get(12), eq.get(13), tournoi));
        matchs.add(buildMatch("8e-M8", eq.get(14), eq.get(15), tournoi));

        return matchs;
    }

    private MatchEntity buildMatch(String label, EquipeDTO a, EquipeDTO b, TournoiEntity tournoi) {
        MatchEntity m = new MatchEntity();
        m.setLabel(label);
        m.setEquipeAId(a.id());
        m.setEquipeBId(b.id());
        m.setTournoi(tournoi);
        m.setDateMatch(LocalDateTime.now().plusDays(new Random().nextInt(10)));

        // Génération aléatoire des scores
        int scoreA = new Random().nextInt(6);
        int scoreB = new Random().nextInt(6);
        m.setScore(scoreA + " - " + scoreB);

        return m;
    }


    public void startTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));
        tournoi.setStatut(TournoiStatus.EN_COURS);
        tournoiRepository.save(tournoi);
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
