package com.nivaso.nivaso_api.repository;

import com.nivaso.nivaso_api.entity.RoomListing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomListingRepository extends JpaRepository<RoomListing, String> {

    // Fetch all listings posted by a specific user
    List<RoomListing> findByOwnerIdOrderByCreatedAtDesc(String ownerId);

    // Fetch active listings in a city with pagination
    Page<RoomListing> findByCityIgnoreCaseAndAvailableTrue(String city, Pageable pageable);

    // Count active listings per city
    long countByCityIgnoreCaseAndAvailableTrue(String city);

    Optional<RoomListing> findByIdWithDetails(String id);

    Page<RoomListing> findAll(Specification<RoomListing> spec, Pageable pageable);
}
