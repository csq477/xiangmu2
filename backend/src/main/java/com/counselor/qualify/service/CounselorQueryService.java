package com.counselor.qualify.service;

import com.counselor.qualify.dto.CounselorDetailDto;
import com.counselor.qualify.dto.CounselorListItemDto;
import com.counselor.qualify.dto.MyRatingDto;
import com.counselor.qualify.dto.RatingViewDto;
import com.counselor.qualify.entity.AppUser;
import com.counselor.qualify.entity.CounselorProfile;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.AppUserRepository;
import com.counselor.qualify.repository.CounselorProfileRepository;
import com.counselor.qualify.repository.CounselorSpecifications;
import com.counselor.qualify.repository.RatingRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CounselorQueryService {

    private final CounselorProfileRepository profileRepository;
    private final AppUserRepository userRepository;
    private final RatingRepository ratingRepository;

    public CounselorQueryService(
            CounselorProfileRepository profileRepository,
            AppUserRepository userRepository,
            RatingRepository ratingRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
        this.ratingRepository = ratingRepository;
    }

    @Transactional(readOnly = true)
    public Page<CounselorListItemDto> search(String certificateNo, String expertise, Double minRating, Pageable pageable) {
        var spec = CounselorSpecifications.publicSearch(certificateNo, expertise, minRating);
        return profileRepository.findAll(spec, pageable).map(this::toListItem);
    }

    @Transactional(readOnly = true)
    public CounselorDetailDto getDetail(Long counselorUserId, int recentLimit, Long currentUserIdIfUser) {
        AppUser u = userRepository
                .findById(counselorUserId)
                .orElseThrow(() -> ApiException.notFound("咨询师不存在"));
        if (u.getRole() != Role.COUNSELOR || !u.isEnabled()) {
            throw ApiException.notFound("咨询师不存在");
        }
        CounselorProfile p = profileRepository
                .findByUser_Id(counselorUserId)
                .orElseThrow(() -> ApiException.notFound("咨询师档案不存在"));

        CounselorDetailDto dto = new CounselorDetailDto();
        dto.setCounselorUserId(counselorUserId);
        dto.setDisplayName(p.getDisplayName());
        dto.setCertificateNo(p.getCertificateNo());
        dto.setExpertise(p.getExpertise());
        dto.setBio(p.getBio());
        dto.setVerificationStatus(p.getVerificationStatus());
        Double avg = ratingRepository.averageScoreByCounselor(counselorUserId);
        dto.setAvgScore(avg != null ? avg : 0);
        dto.setProfessionalismAvg(zeroIfNull(ratingRepository.averageProfessionalismByCounselor(counselorUserId)));
        dto.setEmpathyAvg(zeroIfNull(ratingRepository.averageEmpathyByCounselor(counselorUserId)));
        dto.setResponsibilityAvg(zeroIfNull(ratingRepository.averageResponsibilityByCounselor(counselorUserId)));
        dto.setEffectivenessAvg(zeroIfNull(ratingRepository.averageEffectivenessByCounselor(counselorUserId)));
        dto.setRatingCount(ratingRepository.countByCounselorUserId(counselorUserId));

        List<RatingViewDto> recent = ratingRepository.findByCounselorUserIdOrderByCreatedAtDesc(counselorUserId).stream()
                .limit(recentLimit)
                .map(r -> {
                    boolean mine = currentUserIdIfUser != null && currentUserIdIfUser.equals(r.getUserId());
                    String name;
                    if (r.isAnonymous()) {
                        name = "匿名用户";
                    } else {
                        name = userRepository.findById(r.getUserId()).map(AppUser::getUsername).orElse("用户");
                    }
                    return new RatingViewDto(
                            r.getId(),
                            r.getScore(),
                            r.getProfessionalismScore(),
                            r.getEmpathyScore(),
                            r.getResponsibilityScore(),
                            r.getEffectivenessScore(),
                            r.isAnonymous(),
                            mine,
                            r.getComment(),
                            name,
                            r.getCreatedAt(),
                            r.getUpdatedAt());
                })
                .toList();
        dto.setRecentRatings(recent);

        if (currentUserIdIfUser != null) {
            ratingRepository
                    .findTopByCounselorUserIdAndUserIdOrderByCreatedAtDesc(counselorUserId, currentUserIdIfUser)
                    .ifPresent(r -> dto.setMyRating(new MyRatingDto(
                            r.getId(),
                            r.getScore(),
                            r.getProfessionalismScore(),
                            r.getEmpathyScore(),
                            r.getResponsibilityScore(),
                            r.getEffectivenessScore(),
                            r.isAnonymous(),
                            r.getComment())));
        }

        return dto;
    }

    private CounselorListItemDto toListItem(CounselorProfile p) {
        Long uid = p.getUser().getId();
        Double avg = ratingRepository.averageScoreByCounselor(uid);
        long cnt = ratingRepository.countByCounselorUserId(uid);
        return new CounselorListItemDto(
                uid, p.getDisplayName(), p.getCertificateNo(), p.getExpertise(), p.getVerificationStatus(), avg, cnt);
    }

    private double zeroIfNull(Double value) {
        return value != null ? value : 0.0;
    }
}
