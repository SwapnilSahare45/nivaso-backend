package com.nivaso.nivaso_api.dto;

import com.nivaso.nivaso_api.enums.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RoomListingRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 150)
    private String title;

    private String description;

    @NotBlank(message = "Area name is required")
    private String areaName;

    @NotBlank(message = "City is required")
    private String city;

    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    @NotNull(message = "Monthly rent is required")
    @Positive(message = "Rent must be positive")
    private Integer monthlyRent;

    @PositiveOrZero
    private Integer securityDeposit;

    @PositiveOrZero
    private Integer maintenanceCharges;

    private LocalDate availableFrom;

    @NotNull(message = "Room type is required")
    private RoomType roomType;

    private FurnishingStatus furnishingStatus;

    private Integer totalRooms;

    @Min(1)
    private Integer availableSpots;

    private Gender gender;

    private OccupationPreference occupationPreference;

    private FoodPreference foodPreference;

    private Boolean smokingAllowed;

    private Boolean drinkingAllowed;

    private Boolean wifiAvailable;

    private Boolean parkingAvailable;

    private Boolean attachedBathroom;

}
