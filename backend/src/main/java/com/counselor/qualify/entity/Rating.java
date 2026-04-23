package com.counselor.qualify.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "rating")
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "counselor_user_id", nullable = false)
    private Long counselorUserId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(nullable = false)
    private double score;

    @Column(name = "professionalism_score", nullable = false)
    private int professionalismScore;

    @Column(name = "empathy_score", nullable = false)
    private int empathyScore;

    @Column(name = "responsibility_score", nullable = false)
    private int responsibilityScore;

    @Column(name = "effectiveness_score", nullable = false)
    private int effectivenessScore;

    @Column(length = 500)
    private String comment;

    @Column(name = "is_anonymous", nullable = false)
    private boolean anonymous = false;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    private Instant updatedAt;

    public Long getId() {
        return id;
    }

    public Long getCounselorUserId() {
        return counselorUserId;
    }

    public void setCounselorUserId(Long counselorUserId) {
        this.counselorUserId = counselorUserId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getProfessionalismScore() {
        return professionalismScore;
    }

    public void setProfessionalismScore(int professionalismScore) {
        this.professionalismScore = professionalismScore;
    }

    public int getEmpathyScore() {
        return empathyScore;
    }

    public void setEmpathyScore(int empathyScore) {
        this.empathyScore = empathyScore;
    }

    public int getResponsibilityScore() {
        return responsibilityScore;
    }

    public void setResponsibilityScore(int responsibilityScore) {
        this.responsibilityScore = responsibilityScore;
    }

    public int getEffectivenessScore() {
        return effectivenessScore;
    }

    public void setEffectivenessScore(int effectivenessScore) {
        this.effectivenessScore = effectivenessScore;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public void setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
