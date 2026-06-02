package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.CreateUserRequest;
import com.gustavo.tccjava.dto.request.UpdateProfileRequest;
import com.gustavo.tccjava.dto.response.*;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final FriendshipRepository friendshipRepository;
    private final PostRepository postRepository;
    private final PostLikeRepository postLikeRepository;
    private final CommentRepository commentRepository;

    public void create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())){
            throw new BusinessException("Email already exists");
        }

        User user = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .nickname(request.nickname())
                .birthDate(request.birthDate())
                .password(passwordEncoder.encode(request.password()))
                .profileImage(request.profileImage())
                .build();

        userRepository.save(user);
    }

    public UserResponse me(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getNickname(),
                user.getBirthDate(),
                user.getProfileImage()
        );
    }

    public List<UserSearchResponse> search(String query) {

        return userRepository.search(query)
                .stream()
                .map(user -> new UserSearchResponse(
                        user.getId(),
                        user.getFullName(),
                        user.getEmail(),
                        user.getNickname(),
                        user.getProfileImage()
                ))
                .toList();
    }

    public ProfileResponse profile(
            UUID userId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User authenticatedUser = userRepository
                .findByEmail(email)
                .orElseThrow();

        User profileUser = userRepository
                .findById(userId)
                .orElseThrow();

        boolean isFriend =
                friendshipRepository.areFriends(
                        authenticatedUser,
                        profileUser
                );

        List<PostResponse> posts =
                postRepository
                        .profilePosts(profileUser, isFriend)
                        .stream()
                        .map(post -> {

                            Long likesCount =
                                    postLikeRepository
                                            .countByPost(post);

                            Long commentsCount =
                                    commentRepository
                                            .countByPost(post);

                            List<CommentResponse> comments =
                                    commentRepository
                                            .findByPostOrderByCreatedAtAsc(post)
                                            .stream()
                                            .map(comment ->
                                                    new CommentResponse(
                                                            comment.getId(),
                                                            comment.getContent(),
                                                            comment.getUser().getFullName(),
                                                            comment.getCreatedAt()
                                                    )
                                            )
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
                        })
                        .toList();

        return new ProfileResponse(
                profileUser.getId(),
                profileUser.getFullName(),
                profileUser.getEmail(),
                profileUser.getNickname(),
                profileUser.getBirthDate(),
                profileUser.getProfileImage(),
                isFriend,
                posts
        );
    }

    public void update(
            UpdateProfileRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        user.setFullName(request.fullName());
        user.setNickname(request.nickname());
        user.setProfileImage(request.profileImage());

        userRepository.save(user);
    }
}
