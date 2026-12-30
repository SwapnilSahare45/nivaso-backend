package com.nivaso.nivaso_api.service;

import com.nivaso.nivaso_api.dto.RoomListingRequest;
import com.nivaso.nivaso_api.dto.RoomListingResponse;
import com.nivaso.nivaso_api.entity.RoomListing;
import com.nivaso.nivaso_api.entity.User;
import com.nivaso.nivaso_api.enums.*;
import com.nivaso.nivaso_api.repository.RoomListingRepository;
import com.nivaso.nivaso_api.repository.UserRepository;
import com.nivaso.nivaso_api.specification.RoomListingSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RoomListingService {

    private final RoomListingRepository listingRepository;
    private final UserRepository userRepository;

    @Transactional
    public RoomListingResponse createListing(String ownerEmail, RoomListingRequest req) {
        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        RoomListing listing = RoomListing.builder()
                .owner(owner)
                .title(req.getTitle())
                .description(req.getDescription())
                .areaName(req.getAreaName())
                .city(req.getCity())
                .latitude(req.getLatitude())
                .longitude(req.getLongitude())
                .monthlyRent(req.getMonthlyRent())
                .securityDeposit(req.getSecurityDeposit())
                .maintenanceCharges(req.getMaintenanceCharges() != null ? req.getMaintenanceCharges() : 0)
                .availableFrom(req.getAvailableFrom())
                .roomType(req.getRoomType())
                .furnishingStatus(req.getFurnishingStatus() != null ? req.getFurnishingStatus() : FurnishingStatus.UNFURNISHED)
                .totalRooms(req.getTotalRooms())
                .availableSpots(req.getAvailableSpots() != null ? req.getAvailableSpots() : 1)
                .gender(req.getGender() != null ? req.getGender() : Gender.ANY)
                .occupationPreference(req.getOccupationPreference() != null ? req.getOccupationPreference() : OccupationPreference.ANY)
                .foodPreference(req.getFoodPreference() != null ? req.getFoodPreference() : FoodPreference.ANY)
                .smokingAllowed(Boolean.TRUE.equals(req.getSmokingAllowed()))
                .drinkingAllowed(Boolean.TRUE.equals(req.getDrinkingAllowed()))
                .wifiAvailable(Boolean.TRUE.equals(req.getWifiAvailable()))
                .parkingAvailable(Boolean.TRUE.equals(req.getParkingAvailable()))
                .attachedBathroom(Boolean.TRUE.equals(req.getAttachedBathroom()))
                .build();

        return mapToResponse(listingRepository.save(listing));
    }

    @Transactional(readOnly = true)
    public RoomListingResponse getListingById(String id) {
        RoomListing listing = listingRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new EntityNotFoundException("Listing not found with id: " + id));
        return mapToResponse(listing);
    }

    @Transactional(readOnly = true)
    public Page<RoomListingResponse> searchListings(
            String city, String areaName, Integer minRent, Integer maxRent, RoomType roomType, Gender gender,
            FoodPreference foodPreference, FurnishingStatus furnishingStatus, Boolean wifiAvailable,
            Pageable pageable
    ) {
        Specification<RoomListing> spec = RoomListingSpecification.filterBy(
                city, areaName, minRent, maxRent, roomType,
                gender, foodPreference, furnishingStatus, wifiAvailable
        );

        return listingRepository.findAll(spec, pageable).map(this::mapToResponse);
    }

    private RoomListingResponse mapToResponse(RoomListing r) {
        return RoomListingResponse.builder()
                .id(r.getId())
                .ownerId(r.getOwner().getId())
                .ownerName(r.getOwner().getFullName())
                .title(r.getTitle())
                .description(r.getDescription())
                .areaName(r.getAreaName())
                .city(r.getCity())
                .latitude(r.getLatitude())
                .longitude(r.getLongitude())
                .monthlyRent(r.getMonthlyRent())
                .securityDeposit(r.getSecurityDeposit())
                .maintenanceCharges(r.getMaintenanceCharges())
                .availableFrom(r.getAvailableFrom())
                .available(r.getAvailable())
                .roomType(r.getRoomType())
                .furnishingStatus(r.getFurnishingStatus())
                .totalRooms(r.getTotalRooms())
                .availableSpots(r.getAvailableSpots())
                .gender(r.getGender())
                .occupationPreference(r.getOccupationPreference())
                .foodPreference(r.getFoodPreference())
                .smokingAllowed(r.getSmokingAllowed())
                .drinkingAllowed(r.getDrinkingAllowed())
                .wifiAvailable(r.getWifiAvailable())
                .parkingAvailable(r.getParkingAvailable())
                .attachedBathroom(r.getAttachedBathroom())
                .createdAt(r.getCreatedAt())
                .build();
    }
}
