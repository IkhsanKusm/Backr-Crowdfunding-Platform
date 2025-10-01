package com.project.backr.dto.profile;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatorProfileResponse {
    private String email;
    private String fullName;
    private String pageUrl;
    private String bio;
    private String profilePictureUrl;
    private String coverImageUrl;
}
