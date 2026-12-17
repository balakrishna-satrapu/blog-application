package com.balakrishna.blog.service;

import com.balakrishna.blog.dto.RequestCommentDto;
import com.balakrishna.blog.entity.Comment;
import com.balakrishna.blog.entity.Post;
import com.balakrishna.blog.repository.CommentRepository;
import com.balakrishna.blog.repository.PostRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public Comment addComment(long postId, @Valid RequestCommentDto requestCommentDto) {

        String name = requestCommentDto.getName();
        String email = requestCommentDto.getEmail();
        String commentContent = requestCommentDto.getComment();

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = Comment.builder()
                .name(name)
                .email(email)
                .comment(commentContent)
                .post(post)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return commentRepository.save(comment);
    }


    public List<Comment> getAllCommentsByPostId(long postId) {
        if (!postRepository.existsById(postId)) {
            throw new IllegalArgumentException("Post not found with ID: " + postId);
        }

        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId);
    }

    public Comment getCommentById(long id) {
        return commentRepository.findById(id).orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    public Comment updateCommentById(long id, @Valid RequestCommentDto requestCommentDto) {
        Comment savedComment = this.getCommentById(id);

        savedComment.setName(requestCommentDto.getName());
        savedComment.setEmail(requestCommentDto.getEmail());
        savedComment.setComment(requestCommentDto.getComment());

        return commentRepository.save(savedComment);
    }

    public boolean deleteCommentById(long id) {
        if(commentRepository.findById(id).orElse(null) == null) {
            return false;
        }

        commentRepository.deleteById(id);

        return true;
    }
}
