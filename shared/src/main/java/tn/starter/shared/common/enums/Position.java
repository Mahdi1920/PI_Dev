package tn.starter.shared.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Position {
    GARDIEN,
    DEFENSEUR,
    MILIEU,
    ATTAQUANT;

    @JsonCreator
    public static Position fromString(String value) {
        return Position.valueOf(value.toUpperCase());
    }
}
