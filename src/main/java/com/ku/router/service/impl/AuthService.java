package com.ku.router.service.impl;


import com.ku.router.dto.*;
import com.ku.router.dto.RequestDto.*;
import com.ku.router.dto.ResponseDto.AuthResponse;
import com.ku.router.entity.User;
import com.ku.router.entity.enums.Role;
import com.ku.router.repository.UserRepository;
import com.ku.router.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final OtpService otpService;
    private final EmailService emailService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final RedisTemplate<String, Object> redisTemplate;

    public String requestRegisterOtp(RegisterRequest req) {
        String name=req.getName();
        String email = req.getEmail().toLowerCase();
//        if (userRepository.existsByEmail(email)) {
//            throw new IllegalArgumentException("User already exists");
//        }
        String otp = otpService.generateAndSaveOtp(name,email);
        emailService.sendOtp(email, otp);
        return "OTP_SENT";
    }

    public String verifyOtpAndCreateUser(VerifyOtpRequest req) {
        String email = req.getEmail().toLowerCase();
//        if (userRepository.existsByEmail(email)) {
//            throw new IllegalArgumentException("User already exists");
//        }
        OtpData data = otpService.verifyOtp(email, req.getOtp());
        if (data==null) {
            throw new IllegalArgumentException("Invalid or expired OTP");
        }
        User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(req.getPassword()))
                .role(Role.MEMBER)
                .name(data.getName())
                .emailVerified(true)
                .build();
        userRepository.save(user);
        return "USER_CREATED";
    }

    public AuthResponse login(LoginRequest req) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getEmail().toLowerCase(),
                        req.getPassword()
                )
        );

        User user = userRepository.findByEmail(req.getEmail().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getName(),
                user.getRole().name(),
                user.getTokenVersion()
        );

        return new AuthResponse(token);
    }

    public String updatePassword(UpdatePasswordRequest req) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!passwordEncoder.matches(req.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid old password");
        }

        user.setPassword(passwordEncoder.encode(req.getNewPassword()));
        user.setTokenVersion(user.getTokenVersion() + 1);
        userRepository.save(user);
        return "Password updated successfully";
    }

    public String forgetPassword(ForgetPasswordRequest req) {
        String email = req.getEmail().toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User with this email not found"));

        String otp = otpService.generateAndSaveOtp(user.getName(), email);
        emailService.sendOtp(email, otp);
        return "OTP_SENT";
    }

    public String resetPassword(ResetPasswordRequest req) {
        String email = req.getEmail().toLowerCase();
        OtpData data = otpService.verifyOtp(email, req.getOtp());
        if (data == null) {
            throw new IllegalArgumentException("Invalid or expired OTP");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setPassword(passwordEncoder.encode(req.getNewPassword()));
        user.setTokenVersion(user.getTokenVersion() + 1);
        userRepository.save(user);
        return "Password reset successfully";
    }

    public void logout(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (token == null || !jwtUtil.validateToken(token)) {
            return;
        }

        long remainingTime = jwtUtil.getRemainingTime(token);
        if (remainingTime > 0) {
            redisTemplate.opsForValue().set("BLACKLIST:" + token, "true", Duration.ofMillis(remainingTime));
        }
    }

    public String createProfile(MemberProfileRequest req) {
//        User user=User.builder()
//                .name(req.getName())
//                .batch(req.getBatch())
//                .department(req.getDiscipline())
//                .phone(req.getPhone())
//                .bio(req.getBio())
//                .build();
        System.out.println(req.getEmail());
        User user=userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(req.getName());
        user.setBatch(req.getBatch());
        user.setDepartment(req.getDiscipline());
        user.setPhone(req.getPhone());
        user.setBio(req.getBio());
        userRepository.save(user);
        return "Profile created successfully";
    }
}