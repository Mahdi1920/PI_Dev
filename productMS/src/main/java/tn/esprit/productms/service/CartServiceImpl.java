package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.productms.entity.Cart;
import tn.esprit.productms.mapper.CartMapper;
import tn.esprit.productms.repository.CartRepository;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class CartServiceImpl extends IGenericServiceImpl<CartDTO, Cart, Long> implements ICartService {

    private final CartRepository cartRepository;

    @Override
    public void confirmCommande(Long cartId) {
        cartRepository.confirmCommande(cartId);
    }

    @Override
    public void confirmFacture(Long cartId) {
        cartRepository.confirmFacture(cartId);
    }
}
