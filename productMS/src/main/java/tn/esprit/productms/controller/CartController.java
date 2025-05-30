package tn.esprit.productms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.productms.service.ICartService;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController extends GenericController<CartDTO, Long> {

    private final ICartService cartService;

    @PutMapping("/{id}/confirm-commande")
    public ResponseEntity<Void> confirmCommande(@PathVariable Long id) {
        cartService.confirmCommande(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/confirm-facture")
    public ResponseEntity<Void> confirmFacture(@PathVariable Long id) {
        cartService.confirmFacture(id);
        return ResponseEntity.ok().build();
    }

    // Nouvelle méthode modifiée pour retourner le nombre de lignes du panier
    @GetMapping("/cart-line-count/{userId}")
    public ResponseEntity<Long> getCartLineCount(@PathVariable String userId) {
        long lineCount = cartService.isCartAvailable(userId); // Appel du service pour obtenir le nombre de lignes du panier
        return ResponseEntity.ok(lineCount); // Retourne le nombre de lignes
    }
    @PutMapping("/{id}/confirm-commande-facture")
    public ResponseEntity<Void> confirmCommandeAndSendFacture(@PathVariable Long id) {
        cartService.confirmCommandeAndSendFacture(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getCartStats() {
        return ResponseEntity.ok(cartService.getCartStatistics());
    }


}
