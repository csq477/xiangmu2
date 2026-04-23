package com.counselor.qualify.dto;

import com.counselor.qualify.entity.VerificationStatus;

public record AdminCounselorReviewItemDto(
        Long counselorUserId,
        String username,
        String displayName,
        String certificateNo,
        String expertise,
        VerificationStatus verificationStatus) {}
