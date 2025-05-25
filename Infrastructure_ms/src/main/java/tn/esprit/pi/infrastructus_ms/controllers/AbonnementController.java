package tn.esprit.pi.infrastructus_ms.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.infrastructus_ms.services.IAbonnementService;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RestController
@RequestMapping("/api/abonnements")
public class AbonnementController extends GenericController<AbonnementDTO, Long> {
    public AbonnementController(IAbonnementService service) {
        super();
    }
}