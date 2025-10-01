package com.project.backr.controller;

import com.project.backr.dto.profile.CreatorProfileResponse;
import com.project.backr.dto.profile.UpdateCreatorProfileRequest;
import com.project.backr.service.CreatorProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/profiles")
//@RequiredArgsConstructor
public class CreatorProfileController {
    private final CreatorProfileService creatorProfileService;

    // Constructor injection
    public CreatorProfileController(CreatorProfileService creatorProfileService) {
        this.creatorProfileService = creatorProfileService;
    }

    @GetMapping("/{url}")
    public ResponseEntity<CreatorProfileResponse> getProfileByUrl(@PathVariable String url) {
        CreatorProfileResponse profileResponse = creatorProfileService.getProfileByUrl(url);
        return ResponseEntity.ok(profileResponse);
    }

    @PutMapping("/me")
    public ResponseEntity<CreatorProfileResponse> updateProfile(@RequestBody UpdateCreatorProfileRequest request) {
        CreatorProfileResponse updateProfile = creatorProfileService.updateProfile(request);
        return ResponseEntity.ok(updateProfile);
    }

    @PutMapping("/me/picture")
    public ResponseEntity<CreatorProfileResponse> updateProfilePicture(@RequestParam("file") MultipartFile file) {
        CreatorProfileResponse updatedProfile = creatorProfileService.updateProfilePicture(file);
        return ResponseEntity.ok(updatedProfile);
    }
}
