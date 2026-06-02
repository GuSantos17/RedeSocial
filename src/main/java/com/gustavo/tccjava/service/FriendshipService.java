package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.response.FriendshipResponse;
import com.gustavo.tccjava.entity.Friendship;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.enums.FriendshipStatus;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.exception.NotFoundException;
import com.gustavo.tccjava.repository.FriendshipRepository;
import com.gustavo.tccjava.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FriendshipService {

    private final FriendshipRepository repository;
    private final UserRepository userRepository;

    public void request(
            UUID userId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User requester = userRepository
                .findByEmail(email)
                .orElseThrow();

        User addressee = userRepository
                .findById(userId)
                .orElseThrow();

        if (requester.getId().equals(addressee.getId())) {
            throw new BusinessException(
                    "Você não pode adicionar a si mesmo"
            );
        }

        boolean alreadyExists =
                repository.existsByRequesterAndAddressee(
                        requester,
                        addressee
                );

        if (alreadyExists) {
            throw new BusinessException(
                    "Solicitação já enviada"
            );
        }

        Friendship friendship = Friendship.builder()
                .requester(requester)
                .addressee(addressee)
                .status(FriendshipStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(friendship);
    }

    public void accept(
            UUID friendshipId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        Friendship friendship = repository
                .findByIdAndAddressee(friendshipId, user)
                .orElseThrow(() ->
                        new BusinessException(
                                "Solicitação não encontrada"
                        )
                );

        friendship.setStatus(FriendshipStatus.ACCEPTED);

        repository.save(friendship);
    }

    public List<FriendshipResponse> pending(
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        return repository
                .findByAddresseeAndStatus(
                        user,
                        FriendshipStatus.PENDING
                )
                .stream()
                .map(friendship -> new FriendshipResponse(
                        friendship.getId(),
                        friendship.getRequester().getFullName(),
                        friendship.getRequester().getEmail()
                ))
                .toList();
    }

    public void remove(
            UUID friendId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new NotFoundException(
                        "Usuário não encontrado"
                )
        );

        User friend = userRepository
                .findById(friendId)
                .orElseThrow(() ->
                new NotFoundException(
                        "Amigo não encontrado"
                )
        );;

        Friendship friendship = repository
                .findFriendship(user, friend)
                .orElseThrow(() ->
                        new BusinessException(
                                "Amizade não encontrada"
                        )
                );

        repository.delete(friendship);
    }

    public List<FriendshipResponse> list(
            String query,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        List<Friendship> friendships =
                repository.findAcceptedFriendships(user);

        return friendships
                .stream()
                .map(friendship -> {

                    User friend;

                    if (friendship.getRequester()
                            .getId()
                            .equals(user.getId())) {

                        friend = friendship.getAddressee();

                    } else {

                        friend = friendship.getRequester();
                    }

                    return friend;
                })

                .filter(friend -> {

                    if (query == null || query.isBlank()) {
                        return true;
                    }

                    String normalized =
                            query.toLowerCase();

                    return friend.getFullName()
                            .toLowerCase()
                            .contains(normalized)

                            || friend.getEmail()
                            .toLowerCase()
                            .contains(normalized);
                })

                .map(friend -> new FriendshipResponse(
                        friend.getId(),
                        friend.getFullName(),
                        friend.getEmail()
                ))
                .toList();
    }
}
