package com.nivaso.nivaso_api.specification;

import com.nivaso.nivaso_api.entity.RoomListing;
import com.nivaso.nivaso_api.enums.FoodPreference;
import com.nivaso.nivaso_api.enums.FurnishingStatus;
import com.nivaso.nivaso_api.enums.Gender;
import com.nivaso.nivaso_api.enums.RoomType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RoomListingSpecification {

    public static Specification<RoomListing> filterBy(
            String city,
            String areaName,
            Integer minRent,
            Integer maxRent,
            RoomType roomType,
            Gender gender,
            FoodPreference foodPreference,
            FurnishingStatus furnishingStatus,
            Boolean wifiAvailable
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Always return only active listings in public search
            predicates.add(cb.isTrue(root.get("available")));

            if (city != null && !city.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), city.trim().toLowerCase()));
            }
            if (areaName != null && !areaName.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("areaName")), "%" + areaName.trim().toLowerCase() + "%"));
            }
            if (minRent != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("monthlyRent"), minRent));
            }
            if (maxRent != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("monthlyRent"), maxRent));
            }
            if (roomType != null) {
                predicates.add(cb.equal(root.get("roomType"), roomType));
            }
            if (gender != null && gender != Gender.ANY) {
                predicates.add(root.get("gender").in(gender, Gender.ANY));
            }
            if (foodPreference != null && foodPreference != FoodPreference.ANY) {
                predicates.add(root.get("foodPreference").in(foodPreference, FoodPreference.ANY));
            }
            if (furnishingStatus != null) {
                predicates.add(cb.equal(root.get("furnishingStatus"), furnishingStatus));
            }
            if (wifiAvailable != null && wifiAvailable) {
                predicates.add(cb.isTrue(root.get("wifiAvailable")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

    }

}
