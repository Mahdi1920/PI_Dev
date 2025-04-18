package tn.starter.shared.common.dto;

import java.util.List;

public record CartDTO(Long id, Boolean commande, Boolean facture, List<LineCartDTO> lineCarts) {
}
