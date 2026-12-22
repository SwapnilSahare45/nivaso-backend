package com.nivaso.nivaso_api.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum FoodPreference {
    ANY("Any"),
    VEG_ONLY("Veg Only"),
    NON_VEG_ALLOWED("Non-Veg Allowed");

    private final String label;

    FoodPreference(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
