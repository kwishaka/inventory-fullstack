package org.example.repository;

import org.example.entity.users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<users, Long> {
    Optional<users> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
