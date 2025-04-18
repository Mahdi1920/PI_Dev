package tn.esprit.productms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.controllers.GenericController;
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController extends GenericController<CartDTO,Long> {
}
