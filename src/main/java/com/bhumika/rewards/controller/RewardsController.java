package com.bhumika.rewards.controller;

import com.bhumika.rewards.dto.RewardsResponseDto;
import com.bhumika.rewards.exception.InvalidRequestException;
import com.bhumika.rewards.service.RewardsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * REST Controller for rewards API
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsService rewardsService;

    public RewardsController(RewardsService rewardsService) {
        this.rewardsService = rewardsService;
    }

    @GetMapping
    public RewardsResponseDto getRewards(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        // ✅ Add validation (IMPORTANT)
        if (from == null || to == null) {
            throw new InvalidRequestException("From and To dates are required");
        }

        if (from.isAfter(to)) {
            throw new InvalidRequestException("From date cannot be after To date");
        }

        return rewardsService.getRewards(from, to);
    }
}