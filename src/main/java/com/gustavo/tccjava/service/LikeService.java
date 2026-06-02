package com.gustavo.tccjava.service;

import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.PostLike;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.PostLikeRepository;
import com.gustavo.tccjava.repository.PostRepository;
import com.gustavo.tccjava.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LikeService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostLikeRepository repository;

    public void like(
            UUID postId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        Post post = postRepository
                .findById(postId)
                .orElseThrow();

        boolean alreadyLiked =
                repository.existsByPostAndUser(post, user);

        if (alreadyLiked) {
            throw new BusinessException(
                    "Você já curtiu este post"
            );
        }

        PostLike like = PostLike.builder()
                .post(post)
                .user(user)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(like);
    }

    public void unlike(
            UUID postId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        Post post = postRepository
                .findById(postId)
                .orElseThrow();

        repository.deleteByPostAndUser(post, user);
    }
}
