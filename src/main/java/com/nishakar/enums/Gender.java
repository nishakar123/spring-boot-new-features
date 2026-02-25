package com.nishakar.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Gender {
    MALE("MALE"),
    FEMALE("FEMALE");

    private final String gender;

    @JsonCreator
    public static Gender fromValue(final String gender) {
        for( Gender genderType : Gender.values()) {
            if (genderType.getGender().equalsIgnoreCase(gender)) {
                return genderType;
            }
        }
        throw new IllegalArgumentException("User Type is Invalid '%s'".formatted(gender));
    }
}
