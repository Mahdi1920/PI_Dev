package tn.esprit.pi.eventms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.repository.MatchRepository;
import tn.esprit.pi.eventms.services.TournoiService;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/tournoi")
public class TournoiController extends GenericController<TournoiDTO, Long> {

    private final TournoiService tournoiService;
    private final MatchRepository matchRepository;

    // Override de la méthode add pour ajouter la génération automatique des matchs
    @Override
    @PostMapping("/add")
    public TournoiDTO add(@RequestBody TournoiDTO tournoiDTO) {
        // Création du tournoi
        TournoiDTO createdTournoi = super.add(tournoiDTO);


        return createdTournoi;
    }

    @PostMapping("/generate-matches/{tournoiId}")
    public ResponseEntity<?> generateMatches(@PathVariable Long tournoiId) {
        tournoiService.generateMatchesForTournoi(tournoiId);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Matchs générés avec succès !");
        return ResponseEntity.ok(response);
    }
    @PostMapping("/start/{tournoiId}")
    public ResponseEntity<Map<String, String>> startTournoi(@PathVariable Long tournoiId) {
        tournoiService.startTournoi(tournoiId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Tournoi démarré !");
        return ResponseEntity.ok(response);
    }
    @PostMapping("/terminate/{tournoiId}")
    public ResponseEntity<?> terminateTournoi(@PathVariable Long tournoiId) {
        tournoiService.terminateTournoi(tournoiId);
        return ResponseEntity.ok("Tournoi terminé !");
    }

    @PostMapping("/create-amical/{tournoiId}")
    public ResponseEntity<MatchEntity> createAmicalMatch(
            @PathVariable Long tournoiId,
            @RequestParam String equipe1Id,
            @RequestParam String equipe2Id) {
        System.out.println("createAmicalMatch called with tournoiId=" + tournoiId +
                ", equipe1Id=" + equipe1Id + ", equipe2Id=" + equipe2Id);
        MatchEntity match = tournoiService.createAmicalMatch(tournoiId, equipe1Id, equipe2Id);
        return ResponseEntity.ok(match);
    }

    @GetMapping("/{id}/matchs")
    public List<MatchEntity> getMatchsByTournoi(@PathVariable Long id) {
        return matchRepository.findByTournoiId(id);
    }
    @PostMapping("/avancer/{tournoiId}")
    public ResponseEntity<Map<String, String>> avancerTournoi(@PathVariable Long tournoiId) {
        tournoiService.avancerTournoi(tournoiId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Tournoi avancé au tour suivant !");
        return ResponseEntity.ok(response);
    }



}
