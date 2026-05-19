package com.ku.router.config;

import com.ku.router.dto.CustomUserDetails;
import com.ku.router.service.impl.CustomUserDetailsService;
import com.ku.router.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);


        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            if (token.chars().filter(ch -> ch == '.').count() != 2) {
                filterChain.doFilter(request, response);
                return;
            }

            Boolean isBlacklisted = redisTemplate.hasKey("BLACKLIST:" + token);
            if (isBlacklisted) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token is blacklisted");
                return;
            }

            if (jwtUtil.validateToken(token)) {

                String email = jwtUtil.getEmailFromToken(token);
                Integer versionFromToken = jwtUtil.getVersionFromToken(token);
                
                UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                if (versionFromToken != null && userDetails instanceof CustomUserDetails) {
                    Integer currentVersion = ((CustomUserDetails) userDetails).getTokenVersion();
                    if (!versionFromToken.equals(currentVersion)) {
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        response.getWriter().write("Token is invalid due to password change");
                        return;
                    }
                }

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }
}