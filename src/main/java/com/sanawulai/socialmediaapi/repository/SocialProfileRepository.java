package com.sanawulai.socialmediaapi.repository;

import com.sanawulai.socialmediaapi.models.SocialProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialProfileRepository extends JpaRepository<SocialProfile,Long> {
}
