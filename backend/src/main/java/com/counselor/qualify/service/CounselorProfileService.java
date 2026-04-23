package com.counselor.qualify.service;

import com.counselor.qualify.dto.CounselorDetailDto;
import com.counselor.qualify.dto.CounselorProfileUpdateRequest;
import com.counselor.qualify.entity.CounselorProfile;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.entity.VerificationStatus;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.CounselorProfileRepository;
import com.counselor.qualify.security.AuthPrincipal;
import com.counselor.qualify.security.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class CounselorProfileService {

    private final CounselorProfileRepository profileRepository;
    private final CounselorQueryService counselorQueryService;

    public CounselorProfileService(CounselorProfileRepository profileRepository, CounselorQueryService counselorQueryService) {
        this.profileRepository = profileRepository;
        this.counselorQueryService = counselorQueryService;
    }

    @Transactional(readOnly = true)
    public CounselorDetailDto getMyProfile() {
        AuthPrincipal me = SecurityUtils.requireAuth();
        if (me.getRole() != Role.COUNSELOR) {
            throw ApiException.forbidden("仅咨询师可访问");
        }
        return counselorQueryService.getDetail(me.getId(), 50, null);
    }

    @Transactional
    public CounselorDetailDto updateMyProfile(CounselorProfileUpdateRequest req) {
        AuthPrincipal me = SecurityUtils.requireAuth();
        if (me.getRole() != Role.COUNSELOR) {
            throw ApiException.forbidden("仅咨询师可更新档案");
        }
        CounselorProfile p = profileRepository
                .findByUser_Id(me.getId())
                .orElseThrow(() -> ApiException.notFound("档案不存在"));

        String cert = StringUtils.hasText(req.getCertificateNo()) ? req.getCertificateNo().trim() : null;
        if (cert != null && profileRepository.existsByCertificateNoAndUser_IdNot(cert, me.getId())) {
            throw ApiException.conflict("证书编号已被其他咨询师使用");
        }
        String expertise = StringUtils.hasText(req.getExpertise()) ? req.getExpertise().trim() : null;
        boolean certChanged = !java.util.Objects.equals(p.getCertificateNo(), cert);
        boolean expertiseChanged = !java.util.Objects.equals(p.getExpertise(), expertise);

        p.setDisplayName(req.getDisplayName().trim());
        p.setCertificateNo(cert);
        p.setExpertise(expertise);
        p.setBio(StringUtils.hasText(req.getBio()) ? req.getBio().trim() : null);
        if (certChanged || expertiseChanged) {
            p.setVerificationStatus(VerificationStatus.PENDING);
        }
        profileRepository.save(p);

        return counselorQueryService.getDetail(me.getId(), 50, null);
    }
}
