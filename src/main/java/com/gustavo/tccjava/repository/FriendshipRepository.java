package com.gustavo.tccjava.repository;

import com.gustavo.tccjava.entity.Friendship;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.enums.FriendshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FriendshipRepository
        extends JpaRepository<Friendship, UUID> {

    boolean existsByRequesterAndAddressee(
            User requester,
            User addressee
    );

    Optional<Friendship> findByIdAndAddressee(
            UUID id,
            User addressee
    );

    List<Friendship> findByAddresseeAndStatus(
            User addressee,
            FriendshipStatus status
    );

    @Query("""
            SELECT f
            FROM Friendship f
            WHERE
                f.status = 'ACCEPTED'
                AND (
                    f.requester = :user
                    OR f.addressee = :user
                )
        """)
    List<Friendship> findAcceptedFriendships(
            @Param("user") User user
    );

    @Query("""
        SELECT COUNT(f) > 0
        FROM Friendship f
        WHERE
            f.status = 'ACCEPTED'
            AND (
                (f.requester = :user1 AND f.addressee = :user2)
                OR
                (f.requester = :user2 AND f.addressee = :user1)
            )
        """)
    boolean areFriends(
            @Param("user1") User user1,
            @Param("user2") User user2
    );

    @Query("""
        SELECT f
        FROM Friendship f
        WHERE
            f.status = 'ACCEPTED'
            AND (
                (f.requester = :user1 AND f.addressee = :user2)
                OR
                (f.requester = :user2 AND f.addressee = :user1)
            )
        """)
    Optional<Friendship> findFriendship(
            @Param("user1") User user1,
            @Param("user2") User user2
    );


}
