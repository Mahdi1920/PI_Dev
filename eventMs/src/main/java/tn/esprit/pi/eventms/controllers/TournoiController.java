package tn.esprit.pi.eventms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.eventms.services.TournoiService;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/tournoi")
public class TournoiController extends GenericController<TournoiDTO, Long> {

    private final TournoiService tournoiService;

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
}
