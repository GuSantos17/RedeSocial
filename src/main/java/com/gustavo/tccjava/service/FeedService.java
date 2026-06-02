package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.response.CommentResponse;
import com.gustavo.tccjava.dto.response.PostResponse;
import com.gustavo.tccjava.entity.Friendship;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FeedService {

    private final UserRepository userRepository;
    private final FriendshipRepository friendshipRepository;
    private final PostRepository postRepository;
    private final PostLikeRepository postLikeRepository;
    private final CommentRepository commentRepository;

    public Page<PostResponse> feed(
            Authentication authentication,
            Pageable pageable
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        List<Friendship> friendships =
                friendshipRepository
                        .findAcceptedFriendships(user);

        List<UUID> friendIds = friendships
                .stream()
                .map(friendship -> {

                    if (friendship.getRequester()
                            .getId()
                            .equals(user.getId())) {

                        return friendship
                                .getAddressee()
                                .getId();
                    }

                    return friendship
                            .getRequester()
                            .getId();
                })
                .toList();

        return postRepository
                .feed(friendIds, user, pageable)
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
}
