package com.counselor.qualify.service;

import com.counselor.qualify.dto.RatingWriteRequest;
import com.counselor.qualify.entity.AppUser;
import com.counselor.qualify.entity.Rating;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.error.ApiException;
import com.counselor.qualify.repository.AppUserRepository;
import com.counselor.qualify.repository.RatingRepository;
import com.counselor.qualify.security.AuthPrincipal;
import com.counselor.qualify.security.SecurityUtils;
import java.time.Instant;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RatingService {

    private final AppUserRepository userRepository;
    private final RatingRepository ratingRepository;

    public RatingService(AppUserRepository userRepository, RatingRepository ratingRepository) {
        this.userRepository = userRepository;
        this.ratingRepository = ratingRepository;
    }

    @Transactional
    public void createRating(Long counselorUserId, RatingWriteRequest req) {
        AuthPrincipal me = SecurityUtils.requireAuth();
        if (me.getRole() != Role.USER) {
            throw ApiException.forbidden("仅普通用户可评价咨询师");
        }
        validateTargetCounselor(counselorUserId, me.getId());

        Instant after = Instant.now().minusSeconds(60);
        if (ratingRepository.countByUserIdAndCreatedAtAfter(me.getId(), after) > 0) {
            throw ApiException.badRequest("评价过于频繁，请稍后再试");
        }

        Rating r = new Rating();
        r.setCounselorUserId(counselorUserId);
        r.setUserId(me.getId());
        applyScores(r, req);
        r.setComment(req.getComment());
        r.setAnonymous(Boolean.TRUE.equals(req.getAnonymous()));
        ratingRepository.save(r);
    }

    @Transactional
    public void updateRating(Long ratingId, RatingWriteRequest req) {
        AuthPrincipal me = SecurityUtils.requireAuth();
        if (me.getRole() != Role.USER) {
            throw ApiException.forbidden("仅普通用户可修改评价");
        }
        Rating r = ratingRepository.findByIdAndUserId(ratingId, me.getId()).orElseThrow(() -> ApiException.notFound("评价不存在或无权限"));
        applyScores(r, req);
        r.setComment(req.getComment());
        r.setAnonymous(Boolean.TRUE.equals(req.getAnonymous()));
        r.setUpdatedAt(Instant.now());
        ratingRepository.save(r);
    }

    private void applyScores(Rating rating, RatingWriteRequest req) {
        rating.setProfessionalismScore(req.getProfessionalismScore());
        rating.setEmpathyScore(req.getEmpathyScore());
        rating.setResponsibilityScore(req.getResponsibilityScore());
        rating.setEffectivenessScore(req.getEffectivenessScore());
        rating.setScore((req.getProfessionalismScore()
                        + req.getEmpathyScore()
                        + req.getResponsibilityScore()
                        + req.getEffectivenessScore())
                / 4.0);
    }

    private void validateTargetCounselor(Long counselorUserId, Long raterId) {
        if (counselorUserId.equals(raterId)) {
            throw ApiException.badRequest("不能评价自己");
        }
        AppUser target = userRepository.findById(counselorUserId).orElseThrow(() -> ApiException.notFound("咨询师不存在"));
        if (target.getRole() != Role.COUNSELOR) {
            throw ApiException.badRequest("目标用户不是咨询师");
        }
        if (!target.isEnabled()) {
            throw ApiException.notFound("咨询师不存在");
        }
    }
}
