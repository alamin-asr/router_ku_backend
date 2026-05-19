package com.ku.router.service.impl;

import com.ku.router.dto.RequestDto.UpdateUserRequest;
import com.ku.router.dto.ResponseDto.UserResponse;
import com.ku.router.entity.User;
import com.ku.router.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl {
    private final UserRepository userRepository;

    public UserResponse userInfo(UserDetails userDetails){
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserResponse.from(user);
    }

    public List<UserResponse> getAllUser(){
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .collect(Collectors.toList());
    }



    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getBatch() != null) {
            user.setBatch(request.getBatch());
        }
        if (request.getDepartment() != null) {
            user.setDepartment(request.getDepartment());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getBio() != null) {
            user.setBio(request.getBio());
        }

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser); // ✅ use here
    }

    // 🔥 Put mapper method here
    private UserResponse mapToResponse(User user) {
        return UserResponse.from(user);
    }
    }

