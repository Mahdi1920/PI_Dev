package tn.esprit.pi.infrastructus_ms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.jpa.controllers.GenericController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/infrastructure")
public class InfrastructureController extends GenericController<InfrastructureDTO,Long> {

}
