package tn.esprit.pi.equipems.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.equipems.services.InvitationService;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/invitation")
public class InvitationController extends GenericController<InvitationDTO, String> {

    private final InvitationService invitationService;

    @PostMapping("/send")
    public ResponseEntity<InvitationDTO> sendInvitation(@RequestBody InvitationDTO dto) {
        InvitationDTO invitation = invitationService.sendInvitation(dto);
        return new ResponseEntity<>(invitation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<InvitationDTO> acceptInvitation(@PathVariable String id) {
        InvitationDTO invitation = invitationService.acceptInvitation(id);
        return new ResponseEntity<>(invitation, HttpStatus.OK);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<InvitationDTO> declineInvitation(@PathVariable String id) {
        InvitationDTO invitation = invitationService.refuseInvitation(id); // corrigé ici
        return new ResponseEntity<>(invitation, HttpStatus.OK);
    }

    @GetMapping("/demandes-envoyees/{joueurId}")
    public ResponseEntity<List<InvitationDTO>> getDemandesEnvoyees(@PathVariable String joueurId) {
        List<InvitationDTO> demandesEnvoyees = invitationService.getDemandesEnvoyees(joueurId);
        return new ResponseEntity<>(demandesEnvoyees, HttpStatus.OK);
    }

    @GetMapping("/demandes-recues/{adminId}")
    public ResponseEntity<List<InvitationDTO>> getDemandesRecues(@PathVariable String adminId) {
        List<InvitationDTO> demandesRecues = invitationService.getDemandesRecues(adminId);
        return new ResponseEntity<>(demandesRecues, HttpStatus.OK);
    }

    @GetMapping("/admin/{adminUserId}/team/{teamId}")
    public ResponseEntity<List<InvitationDTO>> getInvitationsForTeam(
            @PathVariable String adminUserId,
            @PathVariable String teamId) {
        List<InvitationDTO> invitations = invitationService.getInvitationsForTeam(adminUserId, teamId);

        if (invitations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return new ResponseEntity<>(invitations, HttpStatus.OK);
    }

    @GetMapping("/pending/{equipeId}")
    public ResponseEntity<List<InvitationDTO>> getPendingInvitationsForEquipe(@PathVariable String equipeId) {
        List<InvitationDTO> invitations = invitationService.getPendingInvitationsForEquipe(equipeId);
        if (invitations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return new ResponseEntity<>(invitations, HttpStatus.OK);
    }


    @GetMapping("/joueur/{joueurId}")
    public List<InvitationDTO> getInvitationsForJoueur(@PathVariable String joueurId) {
        return invitationService.getInvitationsForJoueur(joueurId);
    }

    @GetMapping("/byEquipe/{equipeId}")
    public ResponseEntity<List<InvitationDTO>> getInvitationsByEquipe(@PathVariable String equipeId) {
        List<InvitationDTO> invitations = invitationService.getInvitationsByEquipeId(equipeId);
        return ResponseEntity.ok(invitations);
    }
}



