package tn.esprit.pi.equipems.controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.equipems.services.EquipeService;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.controllers.GenericController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/equipe")
public class EquipeController extends GenericController<EquipeDTO, String> {


    private final EquipeService equipeService;
    private final KeycloakUtils keycloakUtils;

    @PostMapping("/addEquipe")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        String currentUserId = keycloakUtils.getCurrentUserId();
        EquipeDTO dtoWithAdmin = equipeDTO.toBuilder().adminEquipe(currentUserId).build();
        return super.add(dtoWithAdmin);
    }
}
