package com.counselor.qualify.controller;

import com.counselor.qualify.dto.AdminCounselorReviewItemDto;
import com.counselor.qualify.dto.ApiResponse;
import com.counselor.qualify.service.AdminCounselorReviewService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/counselors")
public class AdminCounselorReviewController {

    private final AdminCounselorReviewService reviewService;

    public AdminCounselorReviewController(AdminCounselorReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/pending")
    public ApiResponse<List<AdminCounselorReviewItemDto>> listPending() {
        return ApiResponse.ok(reviewService.listPending());
    }

    @PutMapping("/{counselorUserId}/verify")
    public ApiResponse<Void> verify(@PathVariable Long counselorUserId) {
        reviewService.verify(counselorUserId);
        return ApiResponse.ok(null);
    }

    @PutMapping("/{counselorUserId}/reject")
    public ApiResponse<Void> reject(@PathVariable Long counselorUserId) {
        reviewService.reject(counselorUserId);
        return ApiResponse.ok(null);
    }
}
