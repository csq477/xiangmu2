package com.counselor.qualify.controller;

import com.counselor.qualify.dto.ApiResponse;
import com.counselor.qualify.dto.CounselorDetailDto;
import com.counselor.qualify.dto.CounselorListItemDto;
import com.counselor.qualify.dto.RatingWriteRequest;
import com.counselor.qualify.entity.Role;
import com.counselor.qualify.security.AuthPrincipal;
import com.counselor.qualify.service.CounselorQueryService;
import com.counselor.qualify.service.RatingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/counselors")
public class CounselorPublicController {

    private final CounselorQueryService counselorQueryService;
    private final RatingService ratingService;

    public CounselorPublicController(CounselorQueryService counselorQueryService, RatingService ratingService) {
        this.counselorQueryService = counselorQueryService;
        this.ratingService = ratingService;
    }

    @GetMapping
    public ApiResponse<Page<CounselorListItemDto>> list(
            @RequestParam(required = false) String certificateNo,
            @RequestParam(required = false) String expertise,
            @RequestParam(required = false) Double minRating,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        var pg = PageRequest.of(page, size, Sort.by("displayName").ascending());
        return ApiResponse.ok(counselorQueryService.search(certificateNo, expertise, minRating, pg));
    }

    @GetMapping("/{counselorUserId}")
    public ApiResponse<CounselorDetailDto> detail(@PathVariable Long counselorUserId) {
        Long currentUserId = null;
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof AuthPrincipal p && p.getRole() == Role.USER) {
            currentUserId = p.getId();
        }
        return ApiResponse.ok(counselorQueryService.getDetail(counselorUserId, 20, currentUserId));
    }

    @PostMapping("/{counselorUserId}/ratings")
    public ApiResponse<Void> createRating(
            @PathVariable Long counselorUserId, @Valid @RequestBody RatingWriteRequest req) {
        ratingService.createRating(counselorUserId, req);
        return ApiResponse.ok(null);
    }
}
