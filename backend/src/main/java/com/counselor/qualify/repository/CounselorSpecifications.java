package com.counselor.qualify.repository;

import com.counselor.qualify.entity.CounselorProfile;
import com.counselor.qualify.entity.Rating;
import com.counselor.qualify.entity.Role;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public final class CounselorSpecifications {

    private CounselorSpecifications() {}

    public static Specification<CounselorProfile> publicSearch(String certificateNo, String expertise, Double minRating) {
        return (root, query, cb) -> {
            var userJoin = root.join("user");
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(userJoin.get("role"), Role.COUNSELOR));
            predicates.add(cb.isTrue(userJoin.get("enabled")));

            if (certificateNo != null && !certificateNo.isBlank()) {
                String pattern = "%" + certificateNo.trim().toLowerCase() + "%";
                predicates.add(cb.isNotNull(root.get("certificateNo")));
                predicates.add(cb.like(cb.lower(root.get("certificateNo")), pattern));
            }

            if (expertise != null && !expertise.isBlank()) {
                predicates.add(cb.like(
                        cb.lower(cb.coalesce(root.get("expertise"), "")),
                        "%" + expertise.trim().toLowerCase() + "%"));
            }

            if (minRating != null) {
                Subquery<Double> avgSub = query.subquery(Double.class);
                Root<Rating> ratingRoot = avgSub.from(Rating.class);
                avgSub.select(cb.coalesce(cb.avg(ratingRoot.get("score")), 0.0));
                avgSub.where(cb.equal(ratingRoot.get("counselorUserId"), userJoin.get("id")));
                predicates.add(cb.greaterThanOrEqualTo(avgSub, minRating));
            }

            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }
}
