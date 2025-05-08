package tn.esprit.productms.repository;

import tn.esprit.productms.entity.Cart;
import tn.esprit.productms.entity.LineCart;
import tn.starter.shared.jpa.repositories.BaseRepository;

public interface LineCartRepository extends BaseRepository<LineCart,Long> {
    long countByCart(Cart cart);

}
