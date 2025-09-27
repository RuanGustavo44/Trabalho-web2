package com.demo.demo.repository;

import com.demo.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String id);
    List<User> findByUsernameContaining(String username);
}
