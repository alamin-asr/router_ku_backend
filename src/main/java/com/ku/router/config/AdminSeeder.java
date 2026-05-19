package com.ku.router.config;

import com.ku.router.entity.User;

import com.ku.router.entity.enums.Role;
import com.ku.router.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        boolean adminExists = userRepository.existsByRole(Role.ADMIN);

        if (!adminExists) {

            User admin = User.builder()
                    .name("admin")
                    .email("admin@system.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .isActive(true)
                    .emailVerified(true)
                    .joinedDate(LocalDate.now())
                    .bio("System Administrator")
                    .build();

            userRepository.save(admin);

            System.out.println("✅ Default ADMIN created successfully");
        } else {
            System.out.println("ℹ️ Admin already exists, skipping seeding");
        }
    }
}