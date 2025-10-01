package com.project.backr.service;

import com.project.backr.dto.profile.UpdateCreatorProfileRequest;
import com.project.backr.dto.profile.CreatorProfileResponse;
import org.springframework.web.multipart.MultipartFile;

public interface CreatorProfileService {
    CreatorProfileResponse getProfileByUrl(String url);
    CreatorProfileResponse updateProfile(UpdateCreatorProfileRequest request);
    CreatorProfileResponse updateProfilePicture(MultipartFile file);
}
