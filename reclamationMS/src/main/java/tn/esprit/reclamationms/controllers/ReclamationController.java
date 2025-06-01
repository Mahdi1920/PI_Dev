package tn.esprit.reclamationms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.reclamationms.services.IReclamationInterface;
import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/reclamation")
public class ReclamationController extends GenericController<ReclamationDTO,String> {
    private final IReclamationInterface reclamationService;


    @PostMapping("/add-with-email")
    public ReclamationDTO addWithEmail(@RequestBody ReclamationDTO dto) {
        return reclamationService.addWithEmail(dto);
    }
}
