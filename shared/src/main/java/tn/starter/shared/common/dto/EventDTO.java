package tn.starter.shared.common.dto;
import java.time.LocalDateTime;

public record EventDTO(Long id, String nom,String description, LocalDateTime date, String type) {
}
