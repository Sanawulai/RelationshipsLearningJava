package com.sanawulai.socialmediaapi.repository;

import com.sanawulai.socialmediaapi.models.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialUserRepository extends JpaRepository<SocialUser,Long> {
}
