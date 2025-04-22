package tn.esprit.pi.equipems.controllers;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.services.EquipeService;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.mongo.controllers.GenericController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/equipe")
public class EquipeController extends GenericController<EquipeDTO, String> {




}
