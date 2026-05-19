package com.ku.router.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return new AuditorAwareImpl();
    }
}

class AuditorAwareImpl implements AuditorAware<String> {

    private static final String ANONYMOUS = "anonymous";

    @Override
    @NonNull
    public Optional<String> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return Optional.of(ANONYMOUS);
        }

        Object principal = authentication.getPrincipal();

        // Spring Security user (UserDetails) or Principal Name (String)
        if (principal instanceof UserDetails user) {
            return Optional.ofNullable(user.getUsername());
        }

        if (principal instanceof String s && !s.isBlank()) {
            return Optional.of(s);
        }

        // Fallback: use authentication name

        if(authentication.getName()== null || authentication.getName().isBlank())
            return Optional.of(ANONYMOUS);
        else
            return Optional.of(authentication.getName());

    }
}
