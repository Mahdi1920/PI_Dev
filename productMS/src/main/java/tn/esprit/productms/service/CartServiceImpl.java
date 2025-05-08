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
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.io.IOException;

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


}
