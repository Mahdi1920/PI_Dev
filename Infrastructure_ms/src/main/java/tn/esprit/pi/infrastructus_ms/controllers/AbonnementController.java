package tn.esprit.pi.infrastructus_ms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/abonnement")
public class AbonnementController extends GenericController<AbonnementDTO, Long> {

}

