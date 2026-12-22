package com.nivaso.nivaso_api.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RoomType {
    SINGLE("Single Room"),
    SHARED("Shared Room"),
    ONE_RK("1RK"),
    ONE_BHK("1BHK"),
    TWO_BHK("2BHK"),
    THREE_BHK("3BHK"),
    PG_HOSTEL("PG / Hostel");

    private final String label;

    RoomType(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
