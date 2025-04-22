package tn.starter.shared.common.dto;
import java.util.List;

public record EquipeDTO(String id, String nom, String description, List<JoueurDTO> joueurs) {
}
