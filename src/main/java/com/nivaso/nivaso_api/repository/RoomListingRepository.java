package com.nivaso.nivaso_api.repository;

import com.nivaso.nivaso_api.entity.RoomListing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RoomListingRepository extends JpaRepository<RoomListing, String>, JpaSpecificationExecutor<RoomListing> {

    // Fetch all listings posted by a specific user
    List<RoomListing> findByOwnerIdOrderByCreatedAtDesc(String ownerId);

    // Fetch active listings in a city with pagination
    Page<RoomListing> findByCityIgnoreCaseAndAvailableTrue(String city, Pageable pageable);

    // Count active listings per city
    long countByCityIgnoreCaseAndAvailableTrue(String city);

    @Query("SELECT r FROM RoomListing r JOIN FETCH r.owner WHERE r.id = :id")
    Optional<RoomListing> findByIdWithDetails(@Param("id") String id);

}
