package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.CreateCommentRequest;
import com.gustavo.tccjava.entity.Comment;
import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.repository.CommentRepository;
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

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentRepository repository;

    @Mock
    private PostRepository postRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private CommentService service;

    @Test
    void shouldCreateCommentSuccessfully() {

        UUID postId = UUID.randomUUID();

        CreateCommentRequest request =
                new CreateCommentRequest(
                        "Excelente post!"
                );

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

        service.create(
                postId,
                request,
                authentication
        );

        verify(repository, times(1))
                .save(any(Comment.class));
    }

}
