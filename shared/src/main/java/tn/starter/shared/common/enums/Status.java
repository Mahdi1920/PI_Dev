package tn.starter.shared.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Status {
    PENDING, ACCEPTED, REJECTED;
    @JsonCreator
    public static Position fromString(String value) {
        return Position.valueOf(value.toUpperCase());
    }
}
