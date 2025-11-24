package com.example.JwtSecurityProject.Service;


import com.example.JwtSecurityProject.DTO.UserDTO;
import com.example.JwtSecurityProject.Entity.User;
import com.example.JwtSecurityProject.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private  final  UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder)
    {
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }



    public UserDTO registerUser(UserDTO userDTO){



        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new RuntimeException("User already registered with email: " + userDTO.getEmail());
        }
        User newUser=User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .mobile(userDTO.getMobile())
                .password(passwordEncoder.encode(userDTO.getPassword()))
                .role("USER")
                .build();
        newUser=userRepository.save(newUser);
        return UserDTO.fromEntity(newUser);
    }
}
