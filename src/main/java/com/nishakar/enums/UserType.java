package com.nishakar.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserType {
    ADMIN("ADMIN"),
    USER("USER");

    private final String value;

    @JsonCreator
    public static UserType fromValue(final String type) {
        for( UserType jType : UserType.values()) {
            if (jType.getValue().equalsIgnoreCase(type)) {
                return jType;
            }
        }
        throw new IllegalArgumentException("User Type is Invalid '%s'".formatted(type));
    }
}
