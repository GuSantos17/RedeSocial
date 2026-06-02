package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.CreatePostRequest;
import com.gustavo.tccjava.dto.request.UpdatePostVisibilityRequest;
import com.gustavo.tccjava.dto.response.CommentResponse;
import com.gustavo.tccjava.dto.response.PostResponse;
import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.exception.ForbiddenException;
import com.gustavo.tccjava.exception.NotFoundException;
import com.gustavo.tccjava.repository.CommentRepository;
import com.gustavo.tccjava.repository.PostLikeRepository;
import com.gustavo.tccjava.repository.PostRepository;
import com.gustavo.tccjava.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository repository;
    private final UserRepository userRepository;
    private final PostLikeRepository postLikeRepository;
    private final CommentRepository commentRepository;

    public void create(
            CreatePostRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Usuário não encontrado"
                        ));

        Post post = Post.builder()
                .content(request.content())
                .visibility(request.visibility())
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        repository.save(post);
    }

    public Page<PostResponse> myPosts(
            Authentication authentication,
            Pageable pageable
    ) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Usuário não encontrado"
                        ));

        return repository
                .findByUserOrderByCreatedAtDesc(user, pageable)
                .map(post -> {

                    Long likesCount =
                            postLikeRepository.countByPost(post);

                    Long commentsCount =
                            commentRepository.countByPost(post);

                    List<CommentResponse> comments =
                            commentRepository
                                    .findByPostOrderByCreatedAtAsc(post)
                                    .stream()
                                    .map(comment -> new CommentResponse(
                                            comment.getId(),
                                            comment.getContent(),
                                            comment.getUser().getFullName(),
                                            comment.getCreatedAt()
                                    ))
                                    .toList();

                    return new PostResponse(
                            post.getId(),
                            post.getContent(),
                            post.getVisibility(),
                            post.getCreatedAt(),
                            post.getUser().getFullName(),
                            likesCount,
                            comments,
                            commentsCount
                    );
                });
    }

    public void updateVisibility(
            UUID postId,
            UpdatePostVisibilityRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new NotFoundException(
                        "Usuário não encontrado"
                )
        );;

        Post post = repository
                .findById(postId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Post não encontrado"
                        )
                );;

        if (!post.getUser().getId().equals(user.getId())) {

            throw new ForbiddenException(
                    "Você não pode alterar este post"
            );
        }

        post.setVisibility(request.visibility());

        repository.save(post);
    }
}