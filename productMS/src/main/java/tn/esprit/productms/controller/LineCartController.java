package tn.esprit.productms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.productms.entity.LineCart;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.jpa.controllers.GenericController;
@RestController
@RequestMapping("/api/linecart")
@RequiredArgsConstructor
public class LineCartController extends GenericController<LineCartDTO,Long> {
}
