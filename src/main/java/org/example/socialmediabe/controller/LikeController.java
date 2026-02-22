package org.example.socialmediabe.controller;

import lombok.RequiredArgsConstructor;
import org.example.socialmediabe.model.Like;
import org.example.socialmediabe.service.LikeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class LikeController {
    private final LikeService likeService;

    @PostMapping
    private void likePost(@RequestBody Like like){
        likeService.likePost(like);
    }

    @DeleteMapping("/{id}")
    private void dislikePost(@PathVariable Long id){
        likeService.dislikePost(id);
    }
}
