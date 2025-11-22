package com.example.JwtSecurityProject.Repository;

import com.example.JwtSecurityProject.DTO.UserDTO;
import com.example.JwtSecurityProject.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String username);
}
