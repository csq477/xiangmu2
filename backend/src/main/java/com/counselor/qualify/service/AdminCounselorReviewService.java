package com.counselor.qualify.service;

import com.counselor.qualify.dto.AdminCounselorReviewItemDto;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.entity.VerificationStatus;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.CounselorProfileRepository;
import com.counselor.qualify.security.SecurityUtils;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminCounselorReviewService {

    private final CounselorProfileRepository profileRepository;

    public AdminCounselorReviewService(CounselorProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Transactional(readOnly = true)
    public List<AdminCounselorReviewItemDto> listPending() {
        SecurityUtils.requireRole(Role.ADMIN);
        return profileRepository.findByVerificationStatusOrderByIdDesc(VerificationStatus.PENDING).stream()
                .map(p -> new AdminCounselorReviewItemDto(
                        p.getUser().getId(),
                        p.getUser().getUsername(),
                        p.getDisplayName(),
                        p.getCertificateNo(),
                        p.getExpertise(),
                        p.getVerificationStatus()))
                .toList();
    }

    @Transactional
    public void verify(Long counselorUserId) {
        SecurityUtils.requireRole(Role.ADMIN);
        var profile = profileRepository
                .findByUser_Id(counselorUserId)
                .orElseThrow(() -> ApiException.notFound("咨询师档案不存在"));
        profile.setVerificationStatus(VerificationStatus.VERIFIED);
        profileRepository.save(profile);
    }

    @Transactional
    public void reject(Long counselorUserId) {
        SecurityUtils.requireRole(Role.ADMIN);
        var profile = profileRepository
                .findByUser_Id(counselorUserId)
                .orElseThrow(() -> ApiException.notFound("咨询师档案不存在"));
        profile.setVerificationStatus(VerificationStatus.UNVERIFIED);
        profileRepository.save(profile);
    }
}
