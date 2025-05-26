package tn.esprit.pi.eventms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.eventms.services.TournoiService;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.controllers.GenericController;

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

        try {
            // Générer les matchs après création (sauf tournoi amical)
            tournoiService.generateMatchesForTournoi(createdTournoi.id());
        } catch (Exception e) {
            // Tu peux logger l'erreur, ou ignorer, selon ton besoin
            System.err.println("Erreur génération matchs : " + e.getMessage());
        }

        return createdTournoi;
    }

    @PostMapping("/generate-matches/{tournoiId}")
    public ResponseEntity<?> generateMatches(@PathVariable Long tournoiId) {
        tournoiService.generateMatchesForTournoi(tournoiId);
        return ResponseEntity.ok("Matchs générés avec succès !");
    }

    @PostMapping("/start/{tournoiId}")
    public ResponseEntity<?> startTournoi(@PathVariable Long tournoiId) {
        tournoiService.startTournoi(tournoiId);
        return ResponseEntity.ok("Tournoi démarré !");
    }

    @PostMapping("/terminate/{tournoiId}")
    public ResponseEntity<?> terminateTournoi(@PathVariable Long tournoiId) {
        tournoiService.terminateTournoi(tournoiId);
        return ResponseEntity.ok("Tournoi terminé !");
    }
}
