package com.project.backr.repository;

import com.project.backr.entity.CreatorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CreatorProfileRepository extends JpaRepository<CreatorProfile, String> {
}
