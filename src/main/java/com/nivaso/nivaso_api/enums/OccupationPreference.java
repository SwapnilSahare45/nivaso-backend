package com.nivaso.nivaso_api.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum OccupationPreference {
    ANY("Any"),
    STUDENT("Student"),
    WORKING_PROFESSIONAL("Working Professional"),
    FREELANCER("Freelancer / Remote Worker");

    private final String label;

    OccupationPreference(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
