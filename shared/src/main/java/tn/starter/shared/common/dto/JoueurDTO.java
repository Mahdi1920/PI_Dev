package tn.starter.shared.common.dto;


import tn.starter.shared.common.enums.Position;

public record JoueurDTO(String id, String nom, int age, Position position) {
}
