package com.balakrishna.blog.controller;

import com.balakrishna.blog.dto.RequestPostDto;
import com.balakrishna.blog.entity.Comment;
import com.balakrishna.blog.entity.Post;
import com.balakrishna.blog.service.CommentService;
import com.balakrishna.blog.service.PostService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.apache.coyote.Request;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts")

public class PostController {

    private final PostService postService;

    private final CommentService commentService;

    public PostController(PostService postService, CommentService commentService) {
        this.postService = postService;
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public String createPost(@Valid @ModelAttribute RequestPostDto requestPostDto, BindingResult bindingResult, Model model) {
        // validations of post
        if (bindingResult.hasErrors()) {
            return "posts/create-post";
        }

        Post savedPost = postService.savePost(requestPostDto, false);

        model.addAttribute("msg", "Your Post created successfully");

        return "message";
        // return "redirect:/posts/" + savedPost.getId();
    }

    @PostMapping("/publish")
    public String publishPost(@Valid @ModelAttribute RequestPostDto requestPostDto, BindingResult bindingResult, Model model) {
        // validations of post
        if (bindingResult.hasErrors()) {
            return "posts/create-post";
        }

        Post savedPost = postService.savePost(requestPostDto, true);

        return "redirect: /posts/feed";
        // return "redirect:/posts/" + savedPost.getId();
    }

    @PostMapping("/{id}/publish")
    public String publishCreatedPost(@PathVariable long id) {

        Post savedPost = postService.publishSavedPost(id);

        return "Post Published";

        // return "redirect:/posts/" + savedPost.getId();
    }

    @GetMapping("/feed")
    public String showFeed(Model model) {

        List<Post> postsList = postService.getPosts();

        model.addAttribute("postsList", postsList);

        return "index";
    }

    @GetMapping("/{id}")
    public String showPost(@PathVariable long id, Model model) {

        List<Comment> commentsList = commentService.getAllCommentsByPostId(id);

        model.addAttribute("post", postService.getPostById(id));

        model.addAttribute("commentsList", commentsList);

        return "/posts/post.html";
    }

    @GetMapping("/search")
    public String showSearchedPosts(@RequestParam String postTitle, Model model) {
        List<Post> searchedPostsList = postService.getPostsByTitle(postTitle);

        model.addAttribute("postsList", searchedPostsList);

        return "index";
    }

    @GetMapping("/newPost")
    public String showCreatePostForm(Model model) {
        return "posts/new-post.html";
    }

    @GetMapping("/update/{id}")
    public String updatePost(@PathVariable long id, Model model) {
        Post post = postService.getPostById(id);

        model.addAttribute("post", post);

        return "posts/edit-post.html";
    }

    @PostMapping("/edit/{id}")
    public String editPost(@PathVariable long id,@Valid @ModelAttribute RequestPostDto requestPostDto, Model model) {
        Post post = postService.updatePostById(id, requestPostDto);

        return "redirect: /posts/feed";
    }

    @PostMapping("/delete/{id}")
    public String deletePost(@PathVariable long id, Model model) {
        postService.deletePostById(id);

        return "redirect: /posts/feed";
    }
}
