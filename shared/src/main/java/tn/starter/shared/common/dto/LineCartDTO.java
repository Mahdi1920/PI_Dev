package tn.starter.shared.common.dto;

public record LineCartDTO(    Long id,
                              int quantity,
                              Long produitId,
                              Long cartId     ) {
}
