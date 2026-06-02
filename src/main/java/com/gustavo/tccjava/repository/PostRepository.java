package com.gustavo.tccjava.repository;

import com.gustavo.tccjava.entity.Post;
import com.gustavo.tccjava.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface PostRepository
        extends JpaRepository<Post, UUID> {

    Page<Post> findByUserOrderByCreatedAtDesc(
            User user,
            Pageable pageable
    );

    @Query("""
        SELECT p
        FROM Post p
        WHERE
            p.user = :user
        
            OR (
                p.visibility = 'PUBLIC'
            )
        
            OR (
                p.visibility = 'PRIVATE'
                AND p.user.id IN :friendIds
            )
        
            ORDER BY p.createdAt DESC
        """)
    Page<Post> feed(
            @Param("friendIds") List<UUID> friendIds,
            @Param("user") User user,
            Pageable pageable
    );

    @Query("""
        SELECT p
        FROM Post p
        WHERE
            p.user = :user
            AND (
                p.visibility = 'PUBLIC'
                OR :isFriend = true
            )
        ORDER BY p.createdAt DESC
        """)
    List<Post> profilePosts(
            @Param("user") User user,
            @Param("isFriend") boolean isFriend
    );
}
