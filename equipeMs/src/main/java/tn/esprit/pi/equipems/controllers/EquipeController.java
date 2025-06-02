package tn.esprit.pi.equipems.controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.services.EquipeService;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.controllers.GenericController;
import org.springframework.http.ResponseEntity;
import tn.starter.shared.common.utils.KeycloakUtils;

import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/equipe")
public class EquipeController extends GenericController<EquipeDTO, String> {

    private final EquipeService equipeService;
    private final KeycloakUtils keycloakUtils;

    // Récupérer adminId par equipeId
    @GetMapping("/{equipeId}/admin")
    public ResponseEntity<String> getAdminId(@PathVariable String equipeId) {
        String adminId = equipeService.getAdminIdByEquipeId(equipeId);
        return ResponseEntity.ok(adminId);
    }

    // Vérifier si un utilisateur est admin de l'équipe
    @GetMapping("/{equipeId}/isAdmin/{userId}")
    public ResponseEntity<Boolean> isAdmin(@PathVariable String equipeId, @PathVariable String userId) {
        boolean isAdmin = equipeService.isAdminOfTeam(userId, equipeId);
        return ResponseEntity.ok(isAdmin);
    }

    // Récupérer la liste des IDs des équipes d’un admin
    @GetMapping("/admin/{adminId}/teams")
    public ResponseEntity<List<String>> getTeamsByAdmin(@PathVariable String adminId) {
        List<String> teamIds = equipeService.getTeamIdsByAdminId(adminId);
        return ResponseEntity.ok(teamIds);
    }

    // Positions disponibles dans une équipe
    @GetMapping("/{equipeId}/positions-disponibles")
    public ResponseEntity<List<Position>> getAvailablePositions(@PathVariable String equipeId) {
        List<Position> positions = equipeService.getAvailablePositions(equipeId);
        return ResponseEntity.ok(positions);
    }

    // Membres confirmés d’une équipe
    @GetMapping("/{equipeId}/membres-confirmes")
    public ResponseEntity<List<MembreEquipeEntity>> getMembresConfirmes(@PathVariable String equipeId) {
        List<MembreEquipeEntity> membres = equipeService.getMembresConfirmes(equipeId);
        return ResponseEntity.ok(membres);
    }

    // Supprimer un membre d’une équipe
    @DeleteMapping("/{equipeId}/membres/{joueurId}")
    public ResponseEntity<Void> removeMembre(@PathVariable String equipeId, @PathVariable String joueurId) {
        equipeService.removeMembre(equipeId, joueurId);
        return ResponseEntity.noContent().build();
    }

    // Invitations en attente
    @GetMapping("/{equipeId}/invitations-attente")
    public ResponseEntity<List<InvitationEntity>> getInvitationsEnAttente(@PathVariable String equipeId) {
        List<InvitationEntity> invitations = equipeService.getInvitationsEnAttente(equipeId);
        return ResponseEntity.ok(invitations);
    }
    @GetMapping("/positions")
    public List<Position> getPositions(@RequestParam TypeEquipe typeEquipe) {
        return Position.forEquipeType(typeEquipe);
    }
    @GetMapping("/filterEquipe")
    public ResponseEntity<List<EquipeDTO>> getEquipesByFilters(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status
    ) {
        List<EquipeDTO> equipes = equipeService.getEquipesByFilters(type, status);
        return new ResponseEntity<>(equipes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipeDTO> getEquipeById(@PathVariable String id) {
        EquipeDTO equipe = equipeService.getById(id);
        return ResponseEntity.ok(equipe);
    }
    @GetMapping("/completes")
    public ResponseEntity<List<EquipeDTO>> getEquipesCompletesByType(@RequestParam TypeEquipe type) {
        List<EquipeDTO> equipes = equipeService.getEquipesCompletesByType(type);
        return ResponseEntity.ok(equipes);
    }

    @GetMapping("/admin/reevaluer-equipes")
    public ResponseEntity<Void> reevaluerStatuts() {
        equipeService.reevaluerStatutsEquipes();
        return ResponseEntity.ok().build();
    }



}
