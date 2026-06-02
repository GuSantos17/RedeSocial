package com.gustavo.tccjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gustavo.tccjava.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    @Query("""
        SELECT u
        FROM User u
        WHERE
            LOWER(u.fullName) LIKE LOWER(CONCAT('%', :query, '%'))
            OR LOWER(u.email) LIKE LOWER(CONCAT('%', :query, '%'))
        """)
    List<User> search(
            @Param("query") String query
    );
}
