package tn.esprit.productms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.ProduitDTO;
import tn.starter.shared.jpa.controllers.GenericController;
@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class produitController extends GenericController<ProduitDTO,Long> {
}
