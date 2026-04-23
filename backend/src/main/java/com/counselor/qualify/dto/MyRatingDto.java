package com.counselor.qualify.dto;

public record MyRatingDto(
        Long ratingId,
        double score,
        int professionalismScore,
        int empathyScore,
        int responsibilityScore,
        int effectivenessScore,
        boolean anonymous,
        String comment) {}
