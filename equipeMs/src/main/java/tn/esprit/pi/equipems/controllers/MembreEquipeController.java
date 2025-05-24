



package tn.esprit.pi.equipems.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.equipems.services.MembreEquipeImpl;
import tn.esprit.pi.equipems.services.MembreEquipe;

import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;

@RequiredArgsConstructor
    @RestController
    @RequestMapping("/api/membre")
    public class MembreEquipeController extends GenericController<MembreEquipeDTO, String> {


        private final MembreEquipe membreEquipeService;



        @PostMapping("/join-request")
        public ResponseEntity<?> sendJoinRequest(@RequestParam String joueurId,
                                                 @RequestParam String equipeId,
                                                 @RequestParam Position position) {
            try {
                return ResponseEntity.ok(membreEquipeService.sendRequest(joueurId, equipeId, position));
            } catch (IllegalStateException e) {
                return ResponseEntity.status(409).body(e.getMessage());
            }
        }

        @DeleteMapping("/cancel-request/{invitationId}")
        public ResponseEntity<Void> cancelDemande(@PathVariable String invitationId) {
            membreEquipeService.cancelRequest(invitationId);
            return ResponseEntity.noContent().build();
        }

        @DeleteMapping("/quitter/{joueurId}")
        public ResponseEntity<Void> quitterEquipe(@PathVariable String joueurId) {
            membreEquipeService.leaveEquipe(joueurId);
            return ResponseEntity.noContent().build();
        }
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<MembreEquipeDTO>> getMembresByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(membreEquipeService.getMembresByUserId(userId));
    }


    }

