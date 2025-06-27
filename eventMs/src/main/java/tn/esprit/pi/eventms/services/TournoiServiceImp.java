package tn.esprit.pi.eventms.services;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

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
        System.out.println("Type d'équipe demandé : " + tournoi.getTypeEquipe().name());
        System.out.println("Nombre d’équipes récupérées depuis EquipeClient : " + equipes.size());
        System.out.println("Nombre d’équipes attendu dans le tournoi : " + tournoi.getNombreEquipes());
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
        for (int i = 0; i < equipes.size() - 1; i += 2) {
            EquipeDTO equipeA = equipes.get(i);
            EquipeDTO equipeB = equipes.get(i + 1);
            if (!equipeA.id().equals(equipeB.id())) {
                matchs.add(buildMatch("ED-M" + matchCount++, equipeA, equipeB, tournoi));
            }
            // Optionnel : sinon log ou ignorer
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
                EquipeDTO equipeA = equipes.get(i);
                EquipeDTO equipeB = equipes.get(j);
                if (!equipeA.id().equals(equipeB.id())) {
                    matchs.add(buildMatch("RR-M" + matchCount++, equipeA, equipeB, tournoi));
                }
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
                    EquipeDTO equipeA = poule.get(j);
                    EquipeDTO equipeB = poule.get(k);
                    if (!equipeA.id().equals(equipeB.id())) {
                        matchs.add(buildMatch("P" + pouleNumber + "-M" + matchCount++, equipeA, equipeB, tournoi));
                    }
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

    public MatchEntity createAmicalMatch(Long tournoiId, String equipe1Id, String equipe2Id) {
        System.out.println("createAmicalMatch called with tournoiId=" + tournoiId + ", equipe1Id=" + equipe1Id + ", equipe2Id=" + equipe2Id);
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        if (tournoi.getTypeTournoi() != TypeTournoi.AMICAL) {
            throw new IllegalArgumentException("Ce tournoi n'est pas AMICAL.");
        }

        if (equipe1Id.equals(equipe2Id)) {
            throw new IllegalArgumentException("Les deux équipes doivent être différentes.");
        }

        EquipeDTO equipe1 = equipeClient.getEquipeById(equipe1Id);
        EquipeDTO equipe2 = equipeClient.getEquipeById(equipe2Id);

        if (equipe1 == null || equipe2 == null) {
            throw new RuntimeException("Une ou plusieurs équipes introuvables.");
        }

        System.out.println("Equipes récupérées: " + equipe1.nom() + " vs " + equipe2.nom());

        MatchEntity match = buildMatch("AMICAL-M1", equipe1, equipe2, tournoi);

        // Assignation du score aléatoire ici
        match.setScore(genererScoreAleatoire());

        System.out.println("Match construit avec score aléatoire: " + match);

        return matchRepository.save(match);
    }

    @Transactional
    public void startTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        if (tournoi.getStatut() == TournoiStatus.EN_COURS) {
            throw new RuntimeException("Le tournoi est déjà en cours.");
        }
        if (tournoi.getStatut() == TournoiStatus.TERMINE) {
            throw new RuntimeException("Le tournoi est déjà terminé.");
        }

        List<EquipeDTO> equipes = equipeClient.getEquipesCompletesByType(tournoi.getTypeEquipe().name());

        // Vérification que le nombre d'équipes complètes est suffisant
        if (equipes.size() < tournoi.getNombreEquipes()) {
            throw new RuntimeException("Nombre insuffisant d'équipes complètes pour démarrer le tournoi.");
        }

        // Prendre exactement le nombre d'équipes nécessaires
        equipes = equipes.subList(0, tournoi.getNombreEquipes().intValue());
        Collections.shuffle(equipes);

        tournoi.setStatut(TournoiStatus.EN_COURS);
        tournoiRepository.save(tournoi);

        List<MatchEntity> matchsInitiaux = createEliminationDirecte(equipes, tournoi);
        matchRepository.saveAll(matchsInitiaux);
    }


    @Transactional
    public List<MatchEntity> avancerTournoi(Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        if (tournoi.getStatut() == TournoiStatus.TERMINE) {
            throw new RuntimeException("Le tournoi est déjà terminé. Impossible d'avancer.");
        }
        if (tournoi.getStatut() != TournoiStatus.EN_COURS) {
            throw new RuntimeException("Le tournoi n'est pas en cours. Veuillez d'abord démarrer le tournoi.");
        }

        List<MatchEntity> matchsNonJoues = matchRepository.findByTournoiIdAndScore(tournoiId, "non défini");
        if (matchsNonJoues.isEmpty()) {
            // Vérifier s’il reste un seul gagnant
            List<MatchEntity> tousLesMatchs = matchRepository.findByTournoiId(tournoiId);

            Set<String> gagnants = tousLesMatchs.stream()
                    .filter(m -> !m.getScore().equalsIgnoreCase("non défini"))
                    .map(m -> {
                        String[] scores = m.getScore().split("-");
                        int scoreA = Integer.parseInt(scores[0].trim());
                        int scoreB = Integer.parseInt(scores[1].trim());
                        return scoreA > scoreB ? m.getEquipeAId() : m.getEquipeBId();
                    }).collect(Collectors.toSet());

            if (gagnants.size() == 1) {
                tournoi.setStatut(TournoiStatus.TERMINE);
                tournoiRepository.save(tournoi);
                System.out.println("Tournoi terminé. Gagnant : " + gagnants.iterator().next());
                return Collections.emptyList();
            } else {
                throw new RuntimeException("Aucun match à jouer et plusieurs équipes encore qualifiées.");
            }
        }

        // Simuler les résultats des matchs non joués
        Random random = new Random();
        for (MatchEntity match : matchsNonJoues) {
            int scoreA = random.nextInt(6);
            int scoreB = random.nextInt(6);
            if (scoreA == scoreB) scoreB = (scoreB + 1) % 6;
            match.setScore(scoreA + " - " + scoreB);
            matchRepository.save(match);
        }

        // Déterminer les gagnants de ce tour
        List<String> gagnantsTour = matchsNonJoues.stream()
                .map(m -> {
                    String[] scores = m.getScore().split("-");
                    int scoreA = Integer.parseInt(scores[0].trim());
                    int scoreB = Integer.parseInt(scores[1].trim());
                    return scoreA > scoreB ? m.getEquipeAId() : m.getEquipeBId();
                }).collect(Collectors.toList());

        if (gagnantsTour.size() == 1) {
            tournoi.setStatut(TournoiStatus.TERMINE);
            tournoiRepository.save(tournoi);
            System.out.println("Tournoi terminé. Gagnant : " + gagnantsTour.get(0));
            return Collections.emptyList();
        }

        // Créer les matchs du tour suivant
        Collections.shuffle(gagnantsTour);
        List<MatchEntity> nouveauxMatchs = new ArrayList<>();
        for (int i = 0; i < gagnantsTour.size() - 1; i += 2) {
            MatchEntity nouveauMatch = new MatchEntity();
            nouveauMatch.setTournoi(tournoi);
            nouveauMatch.setEquipeAId(gagnantsTour.get(i));
            nouveauMatch.setEquipeBId(gagnantsTour.get(i + 1));
            nouveauMatch.setScore("non défini");
            matchRepository.save(nouveauMatch);
            nouveauxMatchs.add(nouveauMatch);
        }

        if (gagnantsTour.size() % 2 != 0) {
            System.out.println("L’équipe " + gagnantsTour.get(gagnantsTour.size() - 1) + " est en attente pour le prochain tour.");
        }

        return nouveauxMatchs;
    }





    private String genererScoreAleatoire() {
        Random random = new Random();
        int scoreEquipe1 = random.nextInt(6); // score entre 0 et 5
        int scoreEquipe2 = random.nextInt(6);
        return scoreEquipe1 + " - " + scoreEquipe2;
    }


}
