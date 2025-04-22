package tn.esprit.productms.service;

import tn.starter.shared.common.dto.CartDTO;
import tn.starter.shared.jpa.services.IGenericService;

public interface ICartService extends IGenericService<CartDTO,Long> {
    void confirmCommande(Long cartId);
    void confirmFacture(Long cartId);
}
