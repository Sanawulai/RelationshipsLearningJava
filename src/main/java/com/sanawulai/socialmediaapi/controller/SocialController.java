package com.sanawulai.socialmediaapi.controller;

import com.sanawulai.socialmediaapi.models.SocialUser;
import com.sanawulai.socialmediaapi.service.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocialController {

    @Autowired
    private SocialService socialService;

    @GetMapping("/social/users")
    public ResponseEntity<List<SocialUser>> getUsers(){
        return new ResponseEntity<>(socialService.getAllUsers(),HttpStatus.OK);
    }

    @PostMapping("/social/users")
    public ResponseEntity<SocialUser>savedUser(@RequestBody SocialUser socialUser){
        return new ResponseEntity<>(socialService.savedUser(socialUser),HttpStatus.CREATED);
    }

   @DeleteMapping("/social/users/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId){
        socialService.deleteUser(userId);
       return new ResponseEntity<>("Deleted successfully",HttpStatus.OK);
    }
}
