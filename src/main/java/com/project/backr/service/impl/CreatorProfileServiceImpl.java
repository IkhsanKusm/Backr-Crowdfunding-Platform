package com.project.backr.service.impl;

import com.project.backr.dto.profile.CreatorProfileResponse;
import com.project.backr.dto.profile.UpdateCreatorProfileRequest;
import com.project.backr.entity.CreatorProfile;
import com.project.backr.entity.User;
import com.project.backr.repository.CreatorProfileRepository;
import com.project.backr.repository.UserRepository;
import com.project.backr.service.CreatorProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.backr.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CreatorProfileServiceImpl implements CreatorProfileService {
    private final CreatorProfileRepository creatorProfileRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    @Override
    public CreatorProfileResponse getProfileByUrl(String url) {
        CreatorProfile profile = creatorProfileRepository.findByPageUrl(url)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        User user = profile.getUser();

        return CreatorProfileResponse.builder()
                .email(user.getEmail())
                .fullName(user.getFullName())
                .pageUrl(profile.getPageUrl())
                .bio(profile.getBio())
                .profilePictureUrl(profile.getProfilePictureUrl())
                .coverImageUrl(profile.getCoverImageUrl())
                .build();
    }

    @Override
    @Transactional
    public CreatorProfileResponse updateProfile(UpdateCreatorProfileRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = authentication.getName();

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CreatorProfile profile = creatorProfileRepository.findByUser(user)
                .orElse(CreatorProfile.builder().user(user).build());

        user.setFullName(request.getFullName());
        profile.setPageUrl(request.getPageUrl());
        profile.setBio(request.getBio());

        userRepository.save(user);
        creatorProfileRepository.save(profile);

        return getProfileByUrl(profile.getPageUrl());
    }

    @Override
    @Transactional
    public CreatorProfileResponse updateProfilePicture(MultipartFile file) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = authentication.getName();

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CreatorProfile profile = creatorProfileRepository.findByUser(user)
                .orElse(CreatorProfile.builder().user(user).build());

        // 1. Upload file ke Cloudinary dan dapatkan URL-nya
        String imageUrl = fileStorageService.uploadFile(file);

        // 2. Set URL baru ke profil
        profile.setProfilePictureUrl(imageUrl);

        // 3. Simpan perubahan ke database
        creatorProfileRepository.save(profile);

        return getProfileByUrl(profile.getPageUrl());
    }
}
