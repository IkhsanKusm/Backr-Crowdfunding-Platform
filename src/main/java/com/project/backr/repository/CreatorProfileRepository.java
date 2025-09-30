package com.project.backr.repository;

import com.project.backr.entity.CreatorProfile;
import com.project.backr.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CreatorProfileRepository extends JpaRepository<CreatorProfile, String> {
    Optional<CreatorProfile> findByPageUrl(String pageUrl);
    Optional<CreatorProfile> findByUser(User user);
}
