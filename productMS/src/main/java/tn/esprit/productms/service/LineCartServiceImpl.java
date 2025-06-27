package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import tn.esprit.productms.entity.Cart;
import tn.esprit.productms.entity.LineCart;
import tn.esprit.productms.entity.Produit;
import tn.esprit.productms.mapper.LineCartMapper;
import tn.esprit.productms.repository.CartRepository;
import tn.esprit.productms.repository.LineCartRepository; // Assuming this is the repository for LineCart
import tn.esprit.productms.repository.ProduitRepository;
import tn.starter.shared.common.dto.LineCartDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
@Service
@RequiredArgsConstructor
@Slf4j
public class LineCartServiceImpl extends IGenericServiceImpl<LineCartDTO, LineCart, Long> implements LineCartService {

    private final ProduitRepository produitRepository;
    private final CartRepository cartRepository;
    private final LineCartRepository lineCartRepository;
    private final LineCartMapper lineCartMapper;
    private final KeycloakUtils keycloakUtils;


    @Override
    public LineCartDTO createLineCart(LineCartDTO dto) {
        // Convert DTO to entity
        LineCart lineCart = lineCartMapper.toEntity(dto);

        // Set produit and cart manually
        Produit produit = produitRepository.findById(dto.produitId())
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        Cart cart = cartRepository.findById(dto.cartId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        lineCart.setProduit(produit);
        lineCart.setCart(cart);

        // Save and return DTO
        LineCart saved = lineCartRepository.save(lineCart);
        return lineCartMapper.toDto(saved); // Ensure that toDto() correctly maps cartId and produitId
    }
    //Transactional for managed entity (existed entity) instead of using repository.save(Entity);
    @Transactional
    public void ajoutProdutToCart(LineCartDTO dto,String userId) {
        //check product existance
        Produit produit = produitRepository.findById(dto.produitId())
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        // check input quantity with stock of the product
//        if (produit.getStock() < dto.quantity()) {
//            throw new RuntimeException("Not enough stock available");
//        }
        Assert.isTrue(produit.getStock() > dto.quantity(),
                "Not enough stock available");

        log.info("id :"+ keycloakUtils.getCurrentUserId());
        log.info("email :"+ keycloakUtils.getCurrentUserEmail());
        Cart cart = cartRepository.findByCommandeIsFalseAndFactureIsFalseAndUserid(userId)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .userid(userId)
                            .commande(false)
                            .facture(false)
                            .email("default@example.com")
                            .userName("Unknown")
                            .build();
                    log.info("new cart :" + newCart);
                    if(newCart != null){
                        newCart.setEmail(keycloakUtils.getCurrentUserEmail());
                        newCart.setUserName(keycloakUtils.getCurrentUserFirstName());
                    }
                    return cartRepository.save(newCart);
                });

        cart.setEmail(keycloakUtils.getCurrentUserEmail());
        cart.setUserName(keycloakUtils.getCurrentUserFirstName());
        log.info("exist cart :" + cart);
        cart.getLineCarts().stream()
                .filter(lc -> lc.getProduit().getId()==dto.produitId())
                .findFirst()
                .ifPresentOrElse(
                        lineCart -> {lineCart.setQuantity(lineCart.getQuantity() +1);}
                        ,() -> {
                            LineCart lineCart = LineCart.builder()
                                    .produit(produit)
                                    .quantity(1)
                                    .cart(cart)
                                    .build();
                            lineCartRepository.save(lineCart);

                        });

//        if (existingLineCart != null) {
//            int newQuantity = existingLineCart.getQuantity() + dto.quantity();
//
//            if (produit.getStock() < newQuantity) {
//                throw new RuntimeException("Not enough stock for the updated quantity");
//            }
//
//            existingLineCart.setQuantity(newQuantity);
//            return lineCartMapper.toDto(lineCartRepository.save(existingLineCart));
//        }

//        LineCart lineCart = LineCart.builder()
//                .produit(produit)
//                .quantity(dto.quantity())
//                .cart(cart)
//                .build();

    }

    @Override
    public long getLineCartAvailable(String userId) {
        Cart cart = cartRepository.findByCommandeIsFalseAndFactureIsFalseAndUserid(userId)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .userid(userId)
                            .commande(false)
                            .facture(false)
                            .build();
                    return cartRepository.save(newCart);
                });
        return cart.getId();
    }


}