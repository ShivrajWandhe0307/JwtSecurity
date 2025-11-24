package com.example.JwtSecurityProject.Controller;


import com.example.JwtSecurityProject.Configuration.JwtUtils;
import com.example.JwtSecurityProject.Configuration.MyUserDetailService;
import com.example.JwtSecurityProject.DTO.AuthResponse;

import com.example.JwtSecurityProject.DTO.UserDTO;
import com.example.JwtSecurityProject.Entity.User;
import com.example.JwtSecurityProject.Repository.UserRepository;
import com.example.JwtSecurityProject.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class UserController
{
    private  final UserService userService;
    private final  AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private  final MyUserDetailService userDetailService;
    @PostMapping("/register")
    public ResponseEntity<UserDTO> registerUser(@RequestBody UserDTO userDTO){
        UserDTO user=userService.registerUser(userDTO);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestParam String email, @RequestParam String password)
    {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email,password));
        }
        catch (Exception ex){
            return ResponseEntity.status(401).body("Invalid UserName and Password");
        };

        User user=userRepository.findByEmail(email).get();
        String role=user.getRole();

        String token=jwtUtils.generateToken(user,role);

        AuthResponse responce=new AuthResponse(token,user.getName());
        return ResponseEntity.ok(responce);

    }



    @GetMapping("/admin")
    public ResponseEntity<String> showAdmin(){
        return ResponseEntity.ok("ADMIN");

    }
    @GetMapping("/user")
    public ResponseEntity<String> showUser(){
        return ResponseEntity.ok("USER");

    }
}
