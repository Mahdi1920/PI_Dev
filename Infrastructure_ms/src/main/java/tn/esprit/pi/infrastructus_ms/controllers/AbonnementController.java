package tn.esprit.pi.infrastructus_ms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.infrastructus_ms.services.IAbonnementService;
import tn.starter.shared.common.dto.AbonnementDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RestController
@RequestMapping("/api/abonnements")
@RequiredArgsConstructor
public class AbonnementController extends GenericController<AbonnementDTO, Long> {
   private final IAbonnementService abonnementService ;
}