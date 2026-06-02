package com.gustavo.tccjava.repository;

import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.PostLike;
import com.gustavo.tccjava.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PostLikeRepository
        extends JpaRepository<PostLike, UUID> {

    boolean existsByPostAndUser(
            Post post,
            User user
    );

    void deleteByPostAndUser(
            Post post,
            User user
    );

    long countByPost(Post post);
}
