package com.nivaso.nivaso_api.entity;

import com.nivaso.nivaso_api.enums.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "room_listings",
        indexes = {
                @Index(name = "idx_city", columnList = "city"),
                @Index(name = "idx_city_available", columnList = "city, available"),
                @Index(name = "idx_city_area_name", columnList = "city, area_name"),
                @Index(name = "idx_city_rent", columnList = "city, monthly_rent"),
                @Index(name = "idx_owner", columnList = "owner_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomListing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 120)
    private String areaName;

    @Column(nullable = false, length = 80)
    private String city;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(nullable = false)
    private Integer monthlyRent;

    private Integer securityDeposit;

    @Builder.Default
    private Integer maintenanceCharges = 0;

    @Column(nullable = false)
    private LocalDate availableFrom;

    @Column(nullable = false)
    @Builder.Default
    private Boolean available = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private FurnishingStatus furnishingStatus = FurnishingStatus.UNFURNISHED;

    private Integer totalRooms;

    @Column(nullable = false)
    @Builder.Default
    private Integer availableSpots = 1;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private Gender gender = Gender.ANY;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    @Builder.Default
    private OccupationPreference occupationPreference = OccupationPreference.ANY;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private FoodPreference foodPreference = FoodPreference.ANY;

    @Column(nullable = false)
    @Builder.Default
    private Boolean smokingAllowed = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean drinkingAllowed = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean wifiAvailable = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean parkingAvailable = false;

    @Column(nullable = false)
    @Builder.Default
    private Boolean attachedBathroom = false;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if (this.createdAt == null) {
            this.createdAt = now;
        }
        this.updatedAt = now;
        if (this.availableFrom == null) {
            this.availableFrom = LocalDate.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

}
