package com.project.backr.service;

import com.project.backr.dto.tier.TierRequest;
import com.project.backr.dto.tier.TierResponse;

import java.util.List;

public interface MembershipTierService {
    TierResponse createTier(TierRequest request);
    List<TierResponse> getTiersByCreatorUrl(String url);
    TierResponse updateTier(String tierId, TierRequest request);
    void deleteTier(String tierId);
}
