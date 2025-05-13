package tn.esprit.pi.equipems.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.equipems.services.MembreEquipeImpl;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/membre")
public class MembreEquipeController extends GenericController<MembreEquipeDTO, String> {


    private final MembreEquipeImpl membreEquipeService;

    @PostMapping("/rejoindre/{equipeId}")
    public ResponseEntity<MembreEquipeDTO> rejoindreEquipe(@PathVariable String equipeId, @RequestParam Position position) {
        MembreEquipeDTO membreEquipeDTO = membreEquipeService.rejoindreEquipe(equipeId, position);
        return ResponseEntity.ok(membreEquipeDTO);
    }

}
