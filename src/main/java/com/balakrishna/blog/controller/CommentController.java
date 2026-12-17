package com.balakrishna.blog.controller;

import com.balakrishna.blog.dto.RequestCommentDto;
import com.balakrishna.blog.entity.Comment;
import com.balakrishna.blog.entity.Post;
import com.balakrishna.blog.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/comments")

public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/{postId}")
    public String addComment(@PathVariable long postId, Model model) {
        model.addAttribute("postId", postId);
        return "comments/comment-form.html";
    }

    @PostMapping("/submitComment/{postId}")
    public String submitComment(@PathVariable long postId, @Valid @ModelAttribute RequestCommentDto requestCommentDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "posts/feed";
        }

        commentService.addComment(postId, requestCommentDto);

        return "redirect: /posts/{postId}";
    }

    @GetMapping("/update/{id}")
    public String updateComment(@PathVariable long id, Model model) {
        Comment comment = commentService.getCommentById(id);

        model.addAttribute("comment", comment);

        return "comments/edit-comment.html";
    }

    @PostMapping("/edit/{id}")
    public String editComment(@PathVariable long id, @Valid @ModelAttribute RequestCommentDto requestCommentDto) {
        Comment comment = commentService.updateCommentById(id, requestCommentDto);

        Post post = comment.getPost();
        long postId = post.getId();

        return "redirect: /posts/" + postId;
    }

    @PostMapping("/delete/{postId}/{id}")
    public String deleteComment(@PathVariable long postId, @PathVariable long id) {

        commentService.deleteCommentById(id);

        return "redirect: /posts/" + postId;
    }
}
