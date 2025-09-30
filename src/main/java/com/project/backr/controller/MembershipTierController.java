package com.project.backr.controller;

import com.project.backr.dto.tier.TierRequest;
import com.project.backr.dto.tier.TierResponse;
import com.project.backr.service.MembershipTierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tiers")
//@RequiredArgsConstructor
public class MembershipTierController {
    private final MembershipTierService tierService;

    // Constructor injection
    public MembershipTierController(MembershipTierService tierService) {
        this.tierService = tierService;
    }

    @PostMapping
    public ResponseEntity<TierResponse> createTier(@RequestBody TierRequest request) {
        TierResponse tierResponse = tierService.createTier(request);
        return new ResponseEntity<>(tierResponse, HttpStatus.CREATED);
    }

    @GetMapping("/creator/{url}")
    public ResponseEntity<List<TierResponse>> getTiersByCreatorUrl(@PathVariable String url) {
        List<TierResponse> tiers = tierService.getTiersByCreatorUrl(url);
        return ResponseEntity.ok(tiers);
    }
}
