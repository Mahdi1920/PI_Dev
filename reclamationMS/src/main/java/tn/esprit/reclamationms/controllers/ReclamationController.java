package tn.esprit.reclamationms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.ReclamationDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reclamation")
public class ReclamationController extends GenericController<ReclamationDTO,String> {
}
