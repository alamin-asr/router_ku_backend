package com.ku.router.controller;


import com.ku.router.dto.RequestDto.*;
import com.ku.router.dto.ResponseDto.AuthResponse;
import com.ku.router.service.impl.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth API", description = "API for managing authentication")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register-request")
    @Operation(summary = "Request OTP for registration")
    public ResponseEntity<?> registerRequest(@Valid @RequestBody RegisterRequest req) {
        String res = authService.requestRegisterOtp(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/verify-otp")
    @Operation(summary = "Verify OTP for registration")
    public ResponseEntity<?> verifyOtp(@Valid @RequestBody VerifyOtpRequest req) {
        String res = authService.verifyOtpAndCreateUser(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    @Operation(summary = "Login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        AuthResponse resp = authService.login(req);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/create-profile")
    public ResponseEntity<?> createProfile(MemberProfileRequest req){
     String res=authService.createProfile(req);
     return ResponseEntity.ok(res);
    }

    @PostMapping("/update-password")
    @Operation(summary = "Update password")
    public ResponseEntity<String> updatePassword(@Valid @RequestBody UpdatePasswordRequest req) {
        String res = authService.updatePassword(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/forget-password")
    @Operation(summary = "Forget password")
    public ResponseEntity<String> forgetPassword(@RequestBody ForgetPasswordRequest req) {
        String res = authService.forgetPassword(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/reset-password")
    @Operation(summary = "Reset password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequest req) {
        String res = authService.resetPassword(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(jakarta.servlet.http.HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        authService.logout(token);
        return ResponseEntity.ok("Logged out successfully");
    }


}