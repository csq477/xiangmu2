package com.counselor.qualify.dto;

import java.time.Instant;

public class RatingViewDto {

    private Long id;
    private double score;
    private int professionalismScore;
    private int empathyScore;
    private int responsibilityScore;
    private int effectivenessScore;
    private boolean anonymous;
    private boolean mine;
    private String comment;
    private String raterUsername;
    private Instant createdAt;
    private Instant updatedAt;

    public RatingViewDto(
            Long id,
            double score,
            int professionalismScore,
            int empathyScore,
            int responsibilityScore,
            int effectivenessScore,
            boolean anonymous,
            boolean mine,
            String comment,
            String raterUsername,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.score = score;
        this.professionalismScore = professionalismScore;
        this.empathyScore = empathyScore;
        this.responsibilityScore = responsibilityScore;
        this.effectivenessScore = effectivenessScore;
        this.anonymous = anonymous;
        this.mine = mine;
        this.comment = comment;
        this.raterUsername = raterUsername;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public double getScore() {
        return score;
    }

    public int getProfessionalismScore() {
        return professionalismScore;
    }

    public int getEmpathyScore() {
        return empathyScore;
    }

    public int getResponsibilityScore() {
        return responsibilityScore;
    }

    public int getEffectivenessScore() {
        return effectivenessScore;
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public boolean isMine() {
        return mine;
    }

    public String getComment() {
        return comment;
    }

    public String getRaterUsername() {
        return raterUsername;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
