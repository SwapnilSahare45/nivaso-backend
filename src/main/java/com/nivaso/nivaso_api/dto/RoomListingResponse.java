package com.nivaso.nivaso_api.dto;

import com.nivaso.nivaso_api.enums.*;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
public class RoomListingResponse {

    private String id;
    private String ownerId;
    private String ownerName;
    private String title;
    private String description;
    private String areaName;
    private String city;
    private Double latitude;
    private Double longitude;
    private Integer monthlyRent;
    private Integer securityDeposit;
    private Integer maintenanceCharges;
    private LocalDate availableFrom;
    private Boolean available;
    private RoomType roomType;
    private FurnishingStatus furnishingStatus;
    private Integer totalRooms;
    private Integer availableSpots;
    private Gender gender;
    private OccupationPreference occupationPreference;
    private FoodPreference foodPreference;
    private Boolean smokingAllowed;
    private Boolean drinkingAllowed;
    private Boolean wifiAvailable;
    private Boolean parkingAvailable;
    private Boolean attachedBathroom;
    private Instant createdAt;

}
