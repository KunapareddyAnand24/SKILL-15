package com.klu.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.security.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}