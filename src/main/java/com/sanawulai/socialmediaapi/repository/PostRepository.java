package com.sanawulai.socialmediaapi.repository;

import com.sanawulai.socialmediaapi.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository <Post, Long>{
}
