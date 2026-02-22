package org.example.socialmediabe.controller;

import lombok.RequiredArgsConstructor;
import org.example.socialmediabe.model.Comment;
import org.example.socialmediabe.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

//    private final CommentService commentService;
//
//    @PostMapping
//    public String addComment(@RequestBody Comment comment) {
//        Comment savedComment = commentService.addComment(comment);
//        return "Comment Added with ID: " + savedComment.getId();
//    }
//
//    @GetMapping("/post/{postId}")
//    public List<Comment> getCommentsByPostId(@PathVariable Long postId) {
//        List<Comment> comments = commentService.getCommentsByPostId(postId);
//        return comments;
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteComment(@PathVariable Long id) {
//        commentService.deleteComment(id);
//        return "Comment deleted successfully";
//    }
}