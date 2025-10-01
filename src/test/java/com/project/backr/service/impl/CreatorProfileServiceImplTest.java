package com.project.backr.service.impl;

import com.project.backr.dto.profile.CreatorProfileResponse;
import com.project.backr.dto.profile.UpdateCreatorProfileRequest;
import com.project.backr.entity.CreatorProfile;
import com.project.backr.entity.User;
import com.project.backr.repository.CreatorProfileRepository;
import com.project.backr.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CreatorProfileServiceImplTest {

    @Mock
    private CreatorProfileRepository creatorProfileRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private Authentication authentication;
    @Mock
    private SecurityContext securityContext;

    @InjectMocks
    private CreatorProfileServiceImpl creatorProfileService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void shouldGetProfileByUrlSuccessfully() {
        // Given
        String url = "test-url";
        User mockUser = new User("1", "test@example.com", "pass", "Test User", null);
        CreatorProfile mockProfile = CreatorProfile.builder()
                .pageUrl(url)
                .bio("Test Bio")
                .user(mockUser)
                .build();

        when(creatorProfileRepository.findByPageUrl(url)).thenReturn(Optional.of(mockProfile));

        // When
        CreatorProfileResponse response = creatorProfileService.getProfileByUrl(url);

        // Then
        assertNotNull(response);
        assertEquals("Test User", response.getFullName());
        assertEquals("Test Bio", response.getBio());
    }

    @Test
    void shouldUpdateProfileSuccessfully() {
        // Given
        String userEmail = "creator@example.com";
        UpdateCreatorProfileRequest request = new UpdateCreatorProfileRequest("New Name", "new-url", "New Bio");

        User mockUser = new User();
        mockUser.setEmail(userEmail);
        CreatorProfile mockProfile = new CreatorProfile();
        mockProfile.setUser(mockUser);

        when(authentication.getName()).thenReturn(userEmail);
        when(userRepository.findByEmail(userEmail)).thenReturn(Optional.of(mockUser));
        when(creatorProfileRepository.findByUser(mockUser)).thenReturn(Optional.of(mockProfile));
        when(creatorProfileRepository.findByPageUrl(anyString())).thenReturn(Optional.of(mockProfile));

        // When
        creatorProfileService.updateProfile(request);

        // Then
        verify(userRepository).save(any(User.class));
        verify(creatorProfileRepository).save(any(CreatorProfile.class));
        assertEquals("New Name", mockUser.getFullName());
        assertEquals("New Bio", mockProfile.getBio());
    }
}