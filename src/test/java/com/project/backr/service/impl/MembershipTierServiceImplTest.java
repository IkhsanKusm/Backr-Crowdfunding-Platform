package com.project.backr.service.impl;

import com.project.backr.dto.tier.TierRequest;
import com.project.backr.dto.tier.TierResponse;
import com.project.backr.entity.CreatorProfile;
import com.project.backr.entity.MembershipTier;
import com.project.backr.entity.User;
import com.project.backr.repository.CreatorProfileRepository;
import com.project.backr.repository.MembershipTierRepository;
import com.project.backr.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MembershipTierServiceImplTest {

    @Mock
    private MembershipTierRepository tierRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CreatorProfileRepository creatorProfileRepository;
    @Mock
    private Authentication authentication;
    @Mock
    private SecurityContext securityContext;

    @InjectMocks
    private MembershipTierServiceImpl membershipTierService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void shouldCreateTierSuccessfully() {
        // Given
        String creatorEmail = "creator@example.com";
        TierRequest request = new TierRequest("Gold Tier", 50000L, "Gold benefits");
        User mockCreator = new User();
        mockCreator.setEmail(creatorEmail);

        when(authentication.getName()).thenReturn(creatorEmail);
        when(userRepository.findByEmail(creatorEmail)).thenReturn(Optional.of(mockCreator));

        // When
        membershipTierService.createTier(request);

        // Then
        ArgumentCaptor<MembershipTier> tierCaptor = ArgumentCaptor.forClass(MembershipTier.class);
        verify(tierRepository).save(tierCaptor.capture());
        MembershipTier savedTier = tierCaptor.getValue();

        assertEquals("Gold Tier", savedTier.getName());
        assertEquals(50000L, savedTier.getPrice());
        assertEquals(mockCreator, savedTier.getCreator());
    }

    @Test
    void shouldGetTiersByCreatorUrl() {
        // Given
        String url = "creator-url";
        User mockUser = new User("1", null, null, null, null);
        CreatorProfile mockProfile = CreatorProfile.builder().user(mockUser).build();
        MembershipTier mockTier = MembershipTier.builder().id("tier1").name("Test Tier").price(100L).description("Desc").build();

        when(creatorProfileRepository.findByPageUrl(url)).thenReturn(Optional.of(mockProfile));
        when(tierRepository.findByCreator_Id(mockUser.getId())).thenReturn(Collections.singletonList(mockTier));

        // When
        List<TierResponse> responses = membershipTierService.getTiersByCreatorUrl(url);

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("Test Tier", responses.get(0).getName());
    }
}