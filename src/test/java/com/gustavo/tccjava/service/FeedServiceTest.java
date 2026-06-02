package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.response.PostResponse;
import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.enums.PostVisibility;
import com.gustavo.tccjava.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FeedServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FriendshipRepository friendshipRepository;

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostLikeRepository postLikeRepository;

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private FeedService service;

    @Test
    void shouldReturnFeedSuccessfully() {

        User user = User.builder()
                .email("gustavo@gmail.com")
                .build();

        Post post = Post.builder()
                .content("Meu post")
                .visibility(PostVisibility.PUBLIC)
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        Pageable pageable =
                PageRequest.of(0, 10);

        Page<Post> posts =
                new PageImpl<>(List.of(post));

        when(authentication.getName())
                .thenReturn("gustavo@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(friendshipRepository.findAcceptedFriendships(user))
                .thenReturn(List.of());

        when(postRepository.feed(
                anyList(),
                eq(user),
                eq(pageable)
        )).thenReturn(posts);

        when(postLikeRepository.countByPost(post))
                .thenReturn(0L);

        when(commentRepository.countByPost(post))
                .thenReturn(0L);

        when(commentRepository.findByPostOrderByCreatedAtAsc(post))
                .thenReturn(List.of());

        Page<PostResponse> response =
                service.feed(authentication, pageable);

        assertEquals(1, response.getContent().size());

        assertEquals(
                "Meu post",
                response.getContent()
                        .getFirst()
                        .content()
        );
    }
}