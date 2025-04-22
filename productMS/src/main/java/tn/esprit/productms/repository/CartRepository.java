package tn.esprit.productms.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.productms.entity.Cart;
import tn.starter.shared.jpa.repositories.BaseRepository;

import jakarta.transaction.Transactional;

@Repository
public interface CartRepository extends BaseRepository<Cart, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Cart c SET c.commande = true WHERE c.id = :cartId")
    void confirmCommande(@Param("cartId") Long cartId);

    @Modifying
    @Transactional
    @Query("UPDATE Cart c SET c.facture = true WHERE c.id = :cartId")
    void confirmFacture(@Param("cartId") Long cartId);
}
