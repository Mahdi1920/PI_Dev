package tn.starter.shared.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Position {

    // Football
    GARDIEN("Gardien", TypeEquipe.FOOTBALL),
    DEFENSEUR_CENTRAL("Défenseur central", TypeEquipe.FOOTBALL),
    DEFENSEUR_DROIT("Défenseur droit", TypeEquipe.FOOTBALL),
    DEFENSEUR_GAUCHE("Défenseur gauche", TypeEquipe.FOOTBALL),
    MILIEU_DEFENSIF("Milieu défensif", TypeEquipe.FOOTBALL),
    MILIEU_CENTRAL("Milieu central", TypeEquipe.FOOTBALL),
    MILIEU_OFFENSIF("Milieu offensif", TypeEquipe.FOOTBALL),
    FOOT_AILIER_DROIT("Ailier droit football", TypeEquipe.FOOTBALL),
    FOOT_AILIER_GAUCHE("Ailier gauche football", TypeEquipe.FOOTBALL),
    ATTAQUANT("Attaquant", TypeEquipe.FOOTBALL),
    CAPITAINE("Capitaine", TypeEquipe.FOOTBALL),

    // Handball
    ARRIERE_GAUCHE("Arrière gauche", TypeEquipe.HANDBALL),
    ARRIERE_DROIT("Arrière droit", TypeEquipe.HANDBALL),
    AILIER_GAUCHE("Ailier gauche", TypeEquipe.HANDBALL),
    AILIER_DROIT("Ailier droit", TypeEquipe.HANDBALL),
    PIVOT("Pivot", TypeEquipe.HANDBALL),
    GARDIEN_HANDBALL("Gardien handball", TypeEquipe.HANDBALL),
    CAPITAINE_HANDBALL("Capitaine", TypeEquipe.HANDBALL),

    // Basketball
    POINT_GUARD("Point guard", TypeEquipe.BASKETBALL),
    SHOOTING_GUARD("Shooting guard", TypeEquipe.BASKETBALL),
    SMALL_FORWARD("Small forward", TypeEquipe.BASKETBALL),
    POWER_FORWARD("Power forward", TypeEquipe.BASKETBALL),
    CENTER("Center", TypeEquipe.BASKETBALL),
    CAPITAINE_BASKET("Capitaine", TypeEquipe.BASKETBALL);

    private final String label;
    private final TypeEquipe equipeType;

    Position(String label, TypeEquipe equipeType) {
        this.label = label;
        this.equipeType = equipeType;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    public TypeEquipe getEquipeType() {
        return equipeType;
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
