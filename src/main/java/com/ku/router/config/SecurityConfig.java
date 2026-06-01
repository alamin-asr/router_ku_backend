package com.ku.router.config;

import com.ku.router.service.impl.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http

                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/register-request",
                                "/api/auth/verify-otp",
                                "/api/auth/login",
                                "/api/auth/forget-password",
                                "/api/auth/reset-password",
                                "/api/auth/create-profile",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/actuator/**"
                        ).permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/logout").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/events/upcoming").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/events/past-event").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/workshop/getAll-workshop").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/workshop/get-workshop-by-id").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/competitions/getAllCompetitions").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/workshop/workshop-reg/{id}").hasRole("MEMBER")
                        .requestMatchers(HttpMethod.GET, "/api/workshop/get-workshop/{id}").hasRole("MEMBER")
                        .requestMatchers(HttpMethod.GET, "/api/users/getAllUser").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/events/delete/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/workshop/delete/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/competitions/delete/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/events/update/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/competitions/updateCompetition/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/workshop/create-workshop").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/competitions/createCompetition").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/competitions/delete-reg/").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/competitions/getAllcompetition-reg").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/competitions/competition-reg/{id}").hasRole("MEMBER")
                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ✅ CORS CONFIGURATION
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:5173","http://localhost:5174"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}