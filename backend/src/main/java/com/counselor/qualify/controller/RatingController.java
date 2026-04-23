package com.counselor.qualify.controller;

import com.counselor.qualify.dto.ApiResponse;
import com.counselor.qualify.dto.RatingWriteRequest;
import com.counselor.qualify.service.RatingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PutMapping("/{ratingId}")
    public ApiResponse<Void> update(@PathVariable Long ratingId, @Valid @RequestBody RatingWriteRequest req) {
        ratingService.updateRating(ratingId, req);
        return ApiResponse.ok(null);
    }
}

