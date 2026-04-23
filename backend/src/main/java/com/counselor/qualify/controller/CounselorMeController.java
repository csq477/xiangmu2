package com.counselor.qualify.controller;

import com.counselor.qualify.dto.ApiResponse;
import com.counselor.qualify.dto.CounselorDetailDto;
import com.counselor.qualify.dto.CounselorProfileUpdateRequest;
import com.counselor.qualify.service.CounselorProfileService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/counselor/me")
public class CounselorMeController {

    private final CounselorProfileService counselorProfileService;

    public CounselorMeController(CounselorProfileService counselorProfileService) {
        this.counselorProfileService = counselorProfileService;
    }

    @GetMapping("/profile")
    public ApiResponse<CounselorDetailDto> getProfile() {
        return ApiResponse.ok(counselorProfileService.getMyProfile());
    }

    @PutMapping("/profile")
    public ApiResponse<CounselorDetailDto> updateProfile(@Valid @RequestBody CounselorProfileUpdateRequest req) {
        return ApiResponse.ok(counselorProfileService.updateMyProfile(req));
    }
}
