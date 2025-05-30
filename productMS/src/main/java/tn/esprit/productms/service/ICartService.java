package tn.esprit.productms.service;

import tn.esprit.productms.entity.Cart;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.Map;

public interface ICartService extends IGenericService<CartDTO,Long> {
    Cart confirmCommande(Long cartId);
    Cart confirmFacture(Long cartId);
    long isCartAvailable(String userId);
    void confirmCommandeAndSendFacture(Long cartId);
    Map<String, Long> getCartStatistics();


}
