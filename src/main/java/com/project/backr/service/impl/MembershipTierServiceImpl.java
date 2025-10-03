package com.project.backr.service.impl;

import com.project.backr.dto.tier.TierRequest;
import com.project.backr.dto.tier.TierResponse;
import com.project.backr.entity.CreatorProfile;
import com.project.backr.entity.MembershipTier;
import com.project.backr.entity.User;
import com.project.backr.repository.CreatorProfileRepository;
import com.project.backr.repository.MembershipTierRepository;
import com.project.backr.repository.UserRepository;
import com.project.backr.service.MembershipTierService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MembershipTierServiceImpl implements MembershipTierService {
    private final MembershipTierRepository tierRepository;
    private final UserRepository userRepository;
    private final CreatorProfileRepository creatorProfileRepository;

    @Override
    public TierResponse createTier(TierRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User creator = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Create not found"));

        MembershipTier tier = MembershipTier.builder()
                .name(request.getName())
                .price(request.getPrice())
                .description(request.getDescription())
                .creator(creator)
                .build();
        tierRepository.save(tier);
        return mapToResponse(tier);
    }

    @Override
    public List<TierResponse> getTiersByCreatorUrl(String url) {
        CreatorProfile profile = creatorProfileRepository.findByPageUrl(url)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        List<MembershipTier> tiers = tierRepository.findByCreator_Id(profile.getUser().getId());

        return tiers.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

// Di dalam kelas MembershipTierServiceImpl.java

    @Override
    public TierResponse updateTier(String tierId, TierRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User creator = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        MembershipTier tier = tierRepository.findById(tierId)
                .orElseThrow(() -> new RuntimeException("Tier not found"));

        // Validasi kepemilikan: pastikan kreator yang login adalah pemilik tier ini
        if (!tier.getCreator().getId().equals(creator.getId())) {
            throw new RuntimeException("You are not authorized to update this tier");
        }

        tier.setName(request.getName());
        tier.setPrice(request.getPrice());
        tier.setDescription(request.getDescription());
        tierRepository.save(tier);

        return mapToResponse(tier);
    }

    @Override
    public void deleteTier(String tierId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User creator = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        MembershipTier tier = tierRepository.findById(tierId)
                .orElseThrow(() -> new RuntimeException("Tier not found"));
        // Validasi kepemilikan
        if (!tier.getCreator().getId().equals(creator.getId())) {
            throw new RuntimeException("You are not authorized to delete this tier");
        }
        tierRepository.delete(tier);
    }

    private TierResponse mapToResponse(MembershipTier tier) {
        return TierResponse.builder()
                .id(tier.getId())
                .name(tier.getName())
                .price(tier.getPrice())
                .description(tier.getDescription())
                .build();
    }
}
