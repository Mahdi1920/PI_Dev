package tn.starter.shared.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Position {
    GARDIEN,
    DEFENSEUR,
    MILIEU,
    ATTAQUANT,
    CAPITAINE;

    @JsonCreator
    public static Position fromString(String value) {
        return Position.valueOf(value.toUpperCase());
    }
}
