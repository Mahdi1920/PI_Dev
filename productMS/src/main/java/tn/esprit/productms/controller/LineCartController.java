package tn.esprit.productms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.productms.service.LineCartService;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RestController
@RequestMapping("/api/linecart")
@RequiredArgsConstructor
public class LineCartController extends GenericController<LineCartDTO, Long> {

    private final LineCartService lineCartService;

    @PostMapping("/createlinecart/{userId}")
    public void create(@RequestBody LineCartDTO dto, @PathVariable String userId) {
        lineCartService.ajoutProdutToCart(dto, userId);
    }
    @GetMapping("/getcartavailble/{userId}")
    public long getCartAvailble(@PathVariable String userId) {

        return lineCartService.getLineCartAvailable(userId);
    }

}
