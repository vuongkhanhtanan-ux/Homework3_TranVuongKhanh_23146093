package com.example.demo;

import com.example.demo.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userrepository extends JpaRepository<user, Long> {
    user findByUsername(String username);
}
