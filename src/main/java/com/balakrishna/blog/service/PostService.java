package com.balakrishna.blog.service;

import com.balakrishna.blog.dto.RequestPostDto;
import com.balakrishna.blog.entity.Post;
import com.balakrishna.blog.repository.PostRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    // constructor injection
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // save post service
    public Post savePost(RequestPostDto requestPostDto, boolean published) {

        String content = requestPostDto.getContent();

        String excerpt = (content.length() > 100) ? content.substring(0, 100) + "..." : content;

        System.out.println(excerpt);

        Post post = Post.builder()
                .title(requestPostDto.getTitle())
                .excerpt(excerpt)
                .content(content)
                .author("guest")
                .publishedAt((published) ? (LocalDateTime.now()) : null)
                .published(published)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return postRepository.save(post);
    }

    public Post getPostById(long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public Post publishSavedPost(long id) {

        Post savedPost = this.getPostById(id);

        savedPost.setPublished(true);
        savedPost.setPublishedAt(LocalDateTime.now());

        return postRepository.save(savedPost);
    }

    public List<Post> getPosts() {
        return postRepository.findAll();
    }

    public List<Post> getPostsByTitle(String postTitle) {
        return postRepository.findAllByTitle(postTitle);
    }

    public Post updatePostById(long id, @Valid RequestPostDto requestPostDto) {

        Post savedPost = this.getPostById(id);

        savedPost.setTitle(requestPostDto.getTitle());
        savedPost.setContent(requestPostDto.getContent());

        return postRepository.save(savedPost);
    }

    public void deletePostById(long id) {
        postRepository.deleteById(id);
    }
}
