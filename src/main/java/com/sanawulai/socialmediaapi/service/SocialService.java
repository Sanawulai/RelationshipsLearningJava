package com.sanawulai.socialmediaapi.service;

import com.sanawulai.socialmediaapi.models.SocialUser;
import com.sanawulai.socialmediaapi.repository.SocialUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    private SocialUserRepository socialUserRepository;

    public List<SocialUser> getAllUsers() {
        return socialUserRepository.findAll();
    }

    public SocialUser savedUser(SocialUser socialUser) {
        return socialUserRepository.save(socialUser);
    }

    public SocialUser deleteUser(long id) {
        SocialUser socialUser = socialUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id :: " + id));
        socialUserRepository.delete(socialUser);
        return socialUser;
    }
}
