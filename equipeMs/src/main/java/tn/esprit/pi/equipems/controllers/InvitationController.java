package tn.esprit.pi.equipems.controllers;


import lombok.RequiredArgsConstructor;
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
    public InvitationDTO sendInvitation(@RequestBody InvitationDTO dto) {
        return invitationService.sendInvitation(dto);
    }

    @PutMapping("/{id}/accept")
    public InvitationDTO acceptInvitation(@PathVariable String id) {
        return invitationService.acceptInvitation(id);
    }

    @PutMapping("/{id}/decline")
    public InvitationDTO declineInvitation(@PathVariable String id) {
        return invitationService.declineInvitation(id);
    }

    @GetMapping("/receiver/{receiverId}")
    public List<InvitationDTO> getInvitationsForReceiver(@PathVariable String receiverId) {
        return invitationService.getInvitationsForReceiver(receiverId);
    }
}
