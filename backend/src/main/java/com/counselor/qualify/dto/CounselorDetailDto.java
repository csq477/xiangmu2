package com.counselor.qualify.dto;

import com.counselor.qualify.entity.VerificationStatus;
import java.util.List;

public class CounselorDetailDto {

    private Long counselorUserId;
    private String displayName;
    private String certificateNo;
    private String expertise;
    private String bio;
    private VerificationStatus verificationStatus;
    private double avgScore;
    private double professionalismAvg;
    private double empathyAvg;
    private double responsibilityAvg;
    private double effectivenessAvg;
    private long ratingCount;
    private List<RatingViewDto> recentRatings;

    /** 当前登录普通用户对该咨询师的评价，未登录或非用户角色为 null */
    private MyRatingDto myRating;

    public Long getCounselorUserId() {
        return counselorUserId;
    }

    public void setCounselorUserId(Long counselorUserId) {
        this.counselorUserId = counselorUserId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCertificateNo() {
        return certificateNo;
    }

    public void setCertificateNo(String certificateNo) {
        this.certificateNo = certificateNo;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(double avgScore) {
        this.avgScore = avgScore;
    }

    public long getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(long ratingCount) {
        this.ratingCount = ratingCount;
    }

    public double getProfessionalismAvg() {
        return professionalismAvg;
    }

    public void setProfessionalismAvg(double professionalismAvg) {
        this.professionalismAvg = professionalismAvg;
    }

    public double getEmpathyAvg() {
        return empathyAvg;
    }

    public void setEmpathyAvg(double empathyAvg) {
        this.empathyAvg = empathyAvg;
    }

    public double getResponsibilityAvg() {
        return responsibilityAvg;
    }

    public void setResponsibilityAvg(double responsibilityAvg) {
        this.responsibilityAvg = responsibilityAvg;
    }

    public double getEffectivenessAvg() {
        return effectivenessAvg;
    }

    public void setEffectivenessAvg(double effectivenessAvg) {
        this.effectivenessAvg = effectivenessAvg;
    }

    public List<RatingViewDto> getRecentRatings() {
        return recentRatings;
    }

    public void setRecentRatings(List<RatingViewDto> recentRatings) {
        this.recentRatings = recentRatings;
    }

    public MyRatingDto getMyRating() {
        return myRating;
    }

    public void setMyRating(MyRatingDto myRating) {
        this.myRating = myRating;
    }
}
