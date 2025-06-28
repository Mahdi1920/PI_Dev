package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import tn.esprit.productms.entity.Cart;
import tn.esprit.productms.entity.LineCart;
import tn.esprit.productms.entity.Produit;
import tn.esprit.productms.mapper.CartMapper;
import tn.esprit.productms.mapper.LineCartMapper;
import tn.esprit.productms.repository.CartRepository;
import tn.esprit.productms.repository.LineCartRepository;
import tn.esprit.productms.repository.ProduitRepository;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.common.utils.EmailService;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CartServiceImpl extends IGenericServiceImpl<CartDTO, Cart, Long> implements ICartService {

    private final CartRepository cartRepository;
    private final EmailService emailService;
    private final KeycloakUtils keycloakUtils;
    private final ProduitRepository produitRepository;
    private final LineCartRepository lineCartRepository;
    private final LineCartMapper lineCartMapper; // assuming you map DTOs
    @Override
    public Cart confirmCommande(Long cartId) {
        Cart cart= cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("cart not found"));
        assert cart != null;
        Assert.notNull(cart, "Cart not found");
        cart.setCommande(true);

        //cartRepository.confirmCommande(cartId);



            try {
                emailService.sendEmail(keycloakUtils.getCurrentUserEmail(),"Confirm commande","Votre commande est bien confirmée",null,null,null,null);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        return cartRepository.save(cart);
    }

    @Override
    public Cart confirmFacture(Long cartId) {
        Cart cart= cartRepository.findById(cartId).orElse(null);
        assert cart != null;
        cart.setFacture(true);

        //cartRepository.confirmCommande(cartId);



        try {
            emailService.sendEmail(keycloakUtils.getCurrentUserEmail(),"Confirm facture","Votre facture est bien confirmée",null,null,null,null);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return cartRepository.save(cart);

    }
    @Override
    public long isCartAvailable(String userId) {
        // Chercher le panier par le userId, avec commande et facture à false
        Cart cart = cartRepository.findByCommandeIsFalseAndFactureIsFalseAndUserid(userId)
                .orElse(null); // Si le panier n'existe pas, on retourne 0

        if (cart == null) {
            return 0; // Aucun panier disponible, donc on retourne 0
        }

        // Compter le nombre de LineCart associés à ce panier
        return lineCartRepository.countByCart(cart); // Retourner le nombre de LineCart
    }
    @Override
    public void confirmCommandeAndSendFacture(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));

        cart.setCommande(true);
        cart.setFacture(true);

        // ✅ Email et nom récupérés depuis l'objet Cart
        String email = cart.getEmail();
        String userName = cart.getUserName(); // ou un champ full name si tu l’ajoutes

        // 📅 Date et numéro de facture
        String date = java.time.LocalDate.now().toString();
        String factureId = "FAC-" + cartId + "-" + System.currentTimeMillis();

        // 📄 Contenu HTML de la facture
        double total = 0;
        StringBuilder factureContent = new StringBuilder();

        factureContent.append("<html><body style='font-family: Arial, sans-serif;'>")
                .append("<h1 style='text-align:center;'>Facture</h1>")
                .append("<p><strong>Client :</strong> ").append(userName).append("</p>")
                .append("<p><strong>Email :</strong> ").append(email).append("</p>")
                .append("<p><strong>Date :</strong> ").append(date).append("</p>")
                .append("<p><strong>N° Facture :</strong> ").append(factureId).append("</p>")
                .append("<br/>")
                .append("<table border='1' width='100%' style='border-collapse: collapse; text-align:center;'>")
                .append("<thead><tr style='background-color:#f2f2f2;'>")
                .append("<th>Produit</th><th>Quantité</th><th>Prix unitaire</th><th>Total</th>")
                .append("</tr></thead><tbody>");

        for (LineCart line : cart.getLineCarts()) {
            Produit produit = line.getProduit();
            double lineTotal = line.getQuantity() * produit.getPrix();
            total += lineTotal;

            factureContent.append("<tr>")
                    .append("<td>").append(produit.getNom()).append("</td>")
                    .append("<td>").append(line.getQuantity()).append("</td>")
                    .append("<td>").append(String.format("%.2f", produit.getPrix())).append(" DT</td>")
                    .append("<td>").append(String.format("%.2f", lineTotal)).append(" DT</td>")
                    .append("</tr>");
        }

        factureContent.append("</tbody></table>")
                .append("<h3 style='text-align:right;'>Total général : ")
                .append(String.format("%.2f", total)).append(" DT</h3>")
                .append("</body></html>");

        try {
            emailService.sendEmail(
                    email,
                    "Votre facture #" + factureId,
                    "Bonjour " + userName + ",<br>Merci pour votre commande. Vous trouverez ci-joint votre facture.",
                    null,
                    null,
                    "facture-" + factureId + ".pdf",
                    factureContent.toString()
            );
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de l'envoi de la facture par email", e);
        }

        cartRepository.save(cart);
    }
    @Override
    public Map<String, Long> getCartStatistics() {
        long total = cartRepository.count();
        long confirmed = cartRepository.countByFactureTrueAndCommandeTrue();
        long pending = cartRepository.countByFactureFalseOrCommandeFalse();

        Map<String, Long> stats = new HashMap<>();
        stats.put("Total", total);
        stats.put("Confirmés", confirmed);
        stats.put("En attente", pending);

        return stats;
    }




}
