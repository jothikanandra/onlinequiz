
package com.eexample.onlinequiz.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eexample.onlinequiz.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
