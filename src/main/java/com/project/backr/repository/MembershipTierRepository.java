package com.project.backr.repository;

import com.project.backr.entity.MembershipTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipTierRepository extends JpaRepository<MembershipTier, String> {
    List<MembershipTier> findByCreator_Id(String creatorId);
}
