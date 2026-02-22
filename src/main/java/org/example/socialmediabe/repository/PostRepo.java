package org.example.socialmediabe.repository;

import org.example.socialmediabe.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo extends JpaRepository<Post, Long> {
    List<Post> findAllByUserId(Long userId);
}
