package com.example.JwtSecurityProject.DTO;


import com.example.JwtSecurityProject.Entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO
{
    private Long id;
    private  String name;
    private String email;
    private String password;
    private String mobile;
    private String role;



    public static UserDTO fromEntity(User user){
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .mobile(user.getMobile())
                .role(user.getRole())
                .build();
    }
}
