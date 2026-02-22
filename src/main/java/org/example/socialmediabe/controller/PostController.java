package org.example.socialmediabe.controller;

import lombok.RequiredArgsConstructor;
import org.example.socialmediabe.model.Post;
import org.example.socialmediabe.service.PostService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    public String createPost(@RequestBody Post post){
        Post createPost = postService.createPost(post);
        return "post created" + createPost.getId();
    }
}
