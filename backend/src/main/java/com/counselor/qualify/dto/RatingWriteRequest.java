package com.counselor.qualify.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RatingWriteRequest {

    @NotNull
    @Min(1)
    @Max(5)
    private Integer professionalismScore;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer empathyScore;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer responsibilityScore;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer effectivenessScore;

    @NotNull
    private Boolean anonymous;

    @Size(max = 500)
    private String comment;

    public Integer getProfessionalismScore() {
        return professionalismScore;
    }

    public void setProfessionalismScore(Integer professionalismScore) {
        this.professionalismScore = professionalismScore;
    }

    public Integer getEmpathyScore() {
        return empathyScore;
    }

    public void setEmpathyScore(Integer empathyScore) {
        this.empathyScore = empathyScore;
    }

    public Integer getResponsibilityScore() {
        return responsibilityScore;
    }

    public void setResponsibilityScore(Integer responsibilityScore) {
        this.responsibilityScore = responsibilityScore;
    }

    public Integer getEffectivenessScore() {
        return effectivenessScore;
    }

    public void setEffectivenessScore(Integer effectivenessScore) {
        this.effectivenessScore = effectivenessScore;
    }

    public Boolean getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(Boolean anonymous) {
        this.anonymous = anonymous;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
