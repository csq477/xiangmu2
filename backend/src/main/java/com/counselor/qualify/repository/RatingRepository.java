package com.counselor.qualify.repository;

import com.counselor.qualify.entity.Rating;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findByCounselorUserIdOrderByCreatedAtDesc(Long counselorUserId);

    Optional<Rating> findByIdAndUserId(Long id, Long userId);

    Optional<Rating> findTopByCounselorUserIdAndUserIdOrderByCreatedAtDesc(Long counselorUserId, Long userId);

    long countByUserIdAndCreatedAtAfter(Long userId, Instant after);

    @Query("select coalesce(avg(r.score), 0) from Rating r where r.counselorUserId = :counselorUserId")
    Double averageScoreByCounselor(@Param("counselorUserId") Long counselorUserId);

    @Query("select coalesce(avg(r.professionalismScore), 0) from Rating r where r.counselorUserId = :counselorUserId")
    Double averageProfessionalismByCounselor(@Param("counselorUserId") Long counselorUserId);

    @Query("select coalesce(avg(r.empathyScore), 0) from Rating r where r.counselorUserId = :counselorUserId")
    Double averageEmpathyByCounselor(@Param("counselorUserId") Long counselorUserId);

    @Query("select coalesce(avg(r.responsibilityScore), 0) from Rating r where r.counselorUserId = :counselorUserId")
    Double averageResponsibilityByCounselor(@Param("counselorUserId") Long counselorUserId);

    @Query("select coalesce(avg(r.effectivenessScore), 0) from Rating r where r.counselorUserId = :counselorUserId")
    Double averageEffectivenessByCounselor(@Param("counselorUserId") Long counselorUserId);

    long countByCounselorUserId(Long counselorUserId);
}
