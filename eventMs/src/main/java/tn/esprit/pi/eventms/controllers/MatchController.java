package tn.esprit.pi.eventms.controllers;

import com.fasterxml.jackson.databind.deser.DataFormatReaders;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.eventms.FeignClient.EquipeClient;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.services.MatchService;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.dto.MatchDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/match")
public class MatchController  extends GenericController<MatchDTO, Long> {

    private final MatchService matchService;
    private final EquipeClient equipeClient;

    // Endpoint pour créer un match amical
    @PostMapping("/amical")
    public ResponseEntity<?> createMatchAmical(@RequestBody MatchDTO request) {
        try {
            EquipeDTO equipeA = equipeClient.getEquipeById(request.equipeAId());
            EquipeDTO equipeB = equipeClient.getEquipeById(request.equipeBId());

            if (equipeA == null || equipeB == null) {
                return ResponseEntity.badRequest().body("Une ou plusieurs équipes introuvables.");
            }

            MatchEntity match = matchService.createMatchAmical(
                    request.label(),
                    equipeA,
                    equipeB,
                    request.dateMatch(),
                    request.tournoiId());

            return ResponseEntity.ok(match);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Erreur serveur: " + ex.getMessage());
        }
    }

    @GetMapping("/tournoi/{id}")
    public List<MatchEntity> getMatchsByTournoi(@PathVariable Long id) {
        return matchService.getMatchsByTournoiId(id);
    }



}
