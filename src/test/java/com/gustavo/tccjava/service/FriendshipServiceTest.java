package com.gustavo.tccjava.service;

import com.gustavo.tccjava.entity.Friendship;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.enums.FriendshipStatus;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.FriendshipRepository;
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
class FriendshipServiceTest {

    @Mock
    private FriendshipRepository repository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private FriendshipService service;

    @Test
    void shouldThrowExceptionWhenUserTriesToAddHimself() {

        UUID userId = UUID.randomUUID();

        User user = User.builder()
                .id(userId)
                .email("teste@gmail.com")
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.request(userId, authentication)
                );

        assertEquals(
                "Você não pode adicionar a si mesmo",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionWhenFriendRequestAlreadyExists() {

        UUID friendId = UUID.randomUUID();

        User requester = User.builder()
                .id(UUID.randomUUID())
                .email("teste@gmail.com")
                .build();

        User addressee = User.builder()
                .id(friendId)
                .email("teste1@gmail.com")
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(requester.getEmail()))
                .thenReturn(Optional.of(requester));

        when(userRepository.findById(friendId))
                .thenReturn(Optional.of(addressee));

        when(repository.existsByRequesterAndAddressee(
                requester,
                addressee
        )).thenReturn(true);

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.request(friendId, authentication)
                );

        assertEquals(
                "Solicitação já enviada",
                exception.getMessage()
        );
    }

    @Test
    void shouldCreateFriendRequestSuccessfully() {

        UUID friendId = UUID.randomUUID();

        User requester = User.builder()
                .id(UUID.randomUUID())
                .email("teste@gmail.com")
                .build();

        User addressee = User.builder()
                .id(friendId)
                .email("teste1@gmail.com")
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(requester.getEmail()))
                .thenReturn(Optional.of(requester));

        when(userRepository.findById(friendId))
                .thenReturn(Optional.of(addressee));

        when(repository.existsByRequesterAndAddressee(
                requester,
                addressee
        )).thenReturn(false);

        service.request(friendId, authentication);

        verify(repository, times(1))
                .save(any(Friendship.class));
    }

    @Test
    void shouldAcceptFriendshipSuccessfully() {

        UUID friendshipId = UUID.randomUUID();

        User user = User.builder()
                .email("teste@gmail.com")
                .build();

        Friendship friendship = Friendship.builder()
                .status(FriendshipStatus.PENDING)
                .build();

        when(authentication.getName())
                .thenReturn("teste@gmail.com");

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(repository.findByIdAndAddressee(
                friendshipId,
                user
        )).thenReturn(Optional.of(friendship));

        service.accept(friendshipId, authentication);

        assertEquals(
                FriendshipStatus.ACCEPTED,
                friendship.getStatus()
        );

        verify(repository, times(1))
                .save(friendship);
    }
}