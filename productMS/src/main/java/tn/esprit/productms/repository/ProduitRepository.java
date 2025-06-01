package tn.esprit.productms.repository;

import tn.esprit.productms.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.starter.shared.jpa.repositories.BaseRepository;

public interface ProduitRepository extends BaseRepository<Produit, Long> {
}