package tn.esprit.productms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.productms.entity.Cart;
import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
@Service
@RequiredArgsConstructor
public class CartServiceImpl extends IGenericServiceImpl<CartDTO, Cart,Long> implements ICartService {
}
