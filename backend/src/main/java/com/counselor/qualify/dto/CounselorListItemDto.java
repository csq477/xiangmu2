package com.counselor.qualify.dto;

import com.counselor.qualify.entity.VerificationStatus;

public class CounselorListItemDto {

    private Long counselorUserId;
    private String displayName;
    private String certificateNo;
    private String expertise;
    private VerificationStatus verificationStatus;
    private double avgScore;
    private long ratingCount;

    public CounselorListItemDto(
            Long counselorUserId,
            String displayName,
            String certificateNo,
            String expertise,
            VerificationStatus verificationStatus,
            Double avgScore,
            Long ratingCount) {
        this.counselorUserId = counselorUserId;
        this.displayName = displayName;
        this.certificateNo = certificateNo;
        this.expertise = expertise;
        this.verificationStatus = verificationStatus;
        this.avgScore = avgScore != null ? avgScore : 0;
        this.ratingCount = ratingCount != null ? ratingCount : 0;
    }

    public Long getCounselorUserId() {
        return counselorUserId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCertificateNo() {
        return certificateNo;
    }

    public String getExpertise() {
        return expertise;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public long getRatingCount() {
        return ratingCount;
    }
}
