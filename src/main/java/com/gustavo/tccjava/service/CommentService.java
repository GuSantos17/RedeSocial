package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.CreateCommentRequest;
import com.gustavo.tccjava.entity.Comment;
import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.repository.CommentRepository;
import com.gustavo.tccjava.repository.PostRepository;
import com.gustavo.tccjava.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository repository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public void create(
            UUID postId,
            CreateCommentRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        Post post = postRepository
                .findById(postId)
                .orElseThrow();

        Comment comment = Comment.builder()
                .content(request.content())
                .createdAt(LocalDateTime.now())
                .post(post)
                .user(user)
                .build();

        repository.save(comment);
    }
}
