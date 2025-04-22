package tn.esprit.pi.equipems.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.starter.shared.common.dto.JoueurDTO;
import tn.starter.shared.mongo.controllers.GenericController;



@RequiredArgsConstructor
@RestController
@RequestMapping("/api/joueur")
public class JoueurController  extends GenericController<JoueurDTO, String> {


}
