package com.ku.router.dto.ResponseDto;


import com.ku.router.entity.User;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String role;
    private String department;
    private String batch;
    private String phone;
    private String bio;

    public static UserResponse from(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name()) // e.g. "ADMIN" or "MEMBER"
                .department(user.getDepartment())
                .batch(user.getBatch())
                .phone(user.getPhone())
                .bio(user.getBio())
                .build();
    }
}