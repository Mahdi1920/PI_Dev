package tn.starter.shared.common.dto;
import tn.starter.shared.common.enums.Category;
public record ProduitDTO(Long id, String nom, Double prix, String description, int stock,Category category) {
}
