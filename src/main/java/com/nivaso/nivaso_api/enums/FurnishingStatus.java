package com.nivaso.nivaso_api.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum FurnishingStatus {
    UNFURNISHED("Unfurnished"),
    SEMI_FURNISHED("Semi-Furnished"),
    FULLY_FURNISHED("Fully Furnished");

    private final String label;

    FurnishingStatus(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
