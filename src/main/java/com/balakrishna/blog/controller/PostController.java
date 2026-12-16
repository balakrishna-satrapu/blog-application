package com.balakrishna.blog.controller;

import com.balakrishna.blog.dto.RequestPostDto;
import com.balakrishna.blog.entity.Post;
import com.balakrishna.blog.service.PostService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts")

public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/create")
    public String createPost(@Valid @RequestBody RequestPostDto requestPostDto, BindingResult bindingResult) {
        // validations of post
        if (bindingResult.hasErrors()) {
            return "posts/create-post";
        }

        Post savedPost = postService.savePost(requestPostDto, false);

        return "post saved";
        // return "redirect:/posts/" + savedPost.getId();
    }

    @PostMapping("/publish")
    public String publishPost(@Valid @RequestBody RequestPostDto requestPostDto, BindingResult bindingResult) {
        // validations of post
        if (bindingResult.hasErrors()) {
            return "posts/create-post";
        }

        Post savedPost = postService.savePost(requestPostDto, true);

        return "post published";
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
        model.addAttribute("post", postService.getPostById(id));

        return "/posts/post.html";
    }

    @GetMapping("/search")
    public String showSearchedPosts(@RequestParam String postTitle, Model model) {
        List<Post> searchedPostsList = postService.getPostsByTitle(postTitle);

        model.addAttribute("postsList", searchedPostsList);

        return "index";
    }
}
