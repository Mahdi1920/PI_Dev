package tn.starter.shared.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Position {

    GARDIEN("Gardien", TypeEquipe.FOOTBALL, 1),
    DEFENSEUR("Défenseur", TypeEquipe.FOOTBALL, 4),
    MILIEU("Milieu", TypeEquipe.FOOTBALL, 3),
    ATTAQUANT("Attaquant", TypeEquipe.FOOTBALL, 3),
    CAPITAINE("Capitaine", TypeEquipe.FOOTBALL, 1),

    // Exemples handball
    ARRIERE_GAUCHE("Arrière gauche", TypeEquipe.HANDBALL, 1),
    PIVOT("Pivot", TypeEquipe.HANDBALL, 1),

    // Exemples basketball
    POINT_GUARD("Point guard", TypeEquipe.BASKETBALL, 1),
    SHOOTING_GUARD("Shooting guard", TypeEquipe.BASKETBALL, 1);

    private final String label;
    private final TypeEquipe equipeType;
    private final int maxPerTeam;

    Position(String label, TypeEquipe equipeType, int maxPerTeam) {
        this.label = label;
        this.equipeType = equipeType;
        this.maxPerTeam = maxPerTeam;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    public TypeEquipe getEquipeType() {
        return equipeType;
    }

    public int getMaxPerTeam() {
        return maxPerTeam;
    }

    @JsonCreator
    public static Position fromString(String value) {
        return Arrays.stream(Position.values())
                .filter(p -> p.name().equalsIgnoreCase(value) || p.label.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Position inconnue : " + value));
    }

    public static List<Position> forEquipeType(TypeEquipe type) {
        return Arrays.stream(Position.values())
                .filter(p -> p.getEquipeType() == type)
                .collect(Collectors.toList());
    }
}
