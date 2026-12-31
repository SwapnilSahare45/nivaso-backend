package com.nivaso.nivaso_api.controller;

import com.nivaso.nivaso_api.dto.RoomListingRequest;
import com.nivaso.nivaso_api.dto.RoomListingResponse;
import com.nivaso.nivaso_api.enums.FoodPreference;
import com.nivaso.nivaso_api.enums.FurnishingStatus;
import com.nivaso.nivaso_api.enums.Gender;
import com.nivaso.nivaso_api.enums.RoomType;
import com.nivaso.nivaso_api.service.RoomListingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/listings")
@RequiredArgsConstructor
public class RoomListingController {

    private final RoomListingService listingService;

    @PostMapping
    public ResponseEntity<RoomListingResponse> createListing(
            @Valid @RequestBody RoomListingRequest request,
            @RequestParam(required = false, defaultValue = "test@nivaso.com") String ownerEmail,
            Principal principal
    ) {
        String email = (principal != null) ? principal.getName() : ownerEmail;
        RoomListingResponse created = listingService.createListing(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // search & filter listings with pagination
    @GetMapping
    public ResponseEntity<Page<RoomListingResponse>> searchListings(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String areaName,
            @RequestParam(required = false) Integer minRent,
            @RequestParam(required = false) Integer maxRent,
            @RequestParam(required = false) RoomType roomType,
            @RequestParam(required = false) Gender gender,
            @RequestParam(required = false) FoodPreference foodPreference,
            @RequestParam(required = false) FurnishingStatus furnishingStatus,
            @RequestParam(required = false) Boolean wifiAvailable,
            @PageableDefault(size = 12, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(listingService.searchListings(
                city, areaName, minRent, maxRent, roomType, gender, foodPreference,
                furnishingStatus, wifiAvailable, pageable
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomListingResponse> getListingById(@PathVariable String id) {
        return ResponseEntity.ok(listingService.getListingById(id));
    }

}
