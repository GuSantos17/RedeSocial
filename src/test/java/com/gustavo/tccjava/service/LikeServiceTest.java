package com.gustavo.tccjava.service;

import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.PostLike;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.PostLikeRepository;
import com.gustavo.tccjava.repository.PostRepository;
import com.gustavo.tccjava.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LikeServiceTest {
    @Mock
    private PostRepository postRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PostLikeRepository repository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private LikeService service;

    @Test
    void shouldLikePostSuccessfully() {

        UUID postId = UUID.randomUUID();

        User user = User.builder()
                .email("teste@gmail.com")
                .build();

        Post post = Post.builder()
                .id(postId)
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(postRepository.findById(postId))
                .thenReturn(Optional.of(post));

        when(repository.existsByPostAndUser(post, user))
                .thenReturn(false);

        service.like(postId, authentication);

        verify(repository, times(1))
                .save(any(PostLike.class));
    }

    @Test
    void shouldThrowExceptionWhenPostAlreadyLiked() {

        UUID postId = UUID.randomUUID();

        User user = User.builder()
                .email("teste@gmail.com")
                .build();

        Post post = Post.builder()
                .id(postId)
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(postRepository.findById(postId))
                .thenReturn(Optional.of(post));

        when(repository.existsByPostAndUser(post, user))
                .thenReturn(true);

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.like(postId, authentication)
                );

        assertEquals(
                "Você já curtiu este post",
                exception.getMessage()
        );
    }

    @Test
    void shouldUnlikePostSuccessfully() {

        UUID postId = UUID.randomUUID();

        User user = User.builder()
                .email("gustavo@gmail.com")
                .build();

        Post post = Post.builder()
                .id(postId)
                .build();

        when(authentication.getName())
                .thenReturn("gustavo@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(postRepository.findById(postId))
                .thenReturn(Optional.of(post));

        service.unlike(postId, authentication);

        verify(repository, times(1))
                .deleteByPostAndUser(post, user);
    }
}
