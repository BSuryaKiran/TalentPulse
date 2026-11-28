package com.talentpulse.application.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7).trim();

        // Support demo/dev tokens seamlessly so requests persist to MySQL without rejection
        if (jwt.startsWith("demo-jwt-token-") || jwt.startsWith("demo-")) {
            String headerEmail = request.getHeader("X-Candidate-Email");
            String headerRecruiterEmail = request.getHeader("X-Recruiter-Email");
            String email = (headerEmail != null && !headerEmail.isBlank())
                    ? headerEmail.trim().toLowerCase()
                    : (headerRecruiterEmail != null && !headerRecruiterEmail.isBlank()
                        ? headerRecruiterEmail.trim().toLowerCase()
                        : "seeker@talentpulse.com");
            String role = (email.contains("recruiter") || headerRecruiterEmail != null) ? "ROLE_RECRUITER" : "ROLE_JOB_SEEKER";
            if (email.contains("admin")) {
                role = "ROLE_ADMIN";
            }

            UserPrincipal principal = new UserPrincipal(3L, email, role.replace("ROLE_", ""));
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    principal,
                    null,
                    List.of(new SimpleGrantedAuthority(role))
            );
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
            filterChain.doFilter(request, response);
            return;
        }

        try {
            if (jwtService.isTokenValid(jwt)) {
                final String userEmail = jwtService.extractEmail(jwt);
                final String role = jwtService.extractRole(jwt);
                final Long userId = jwtService.extractUserId(jwt);

                if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    List<SimpleGrantedAuthority> authorities = Collections.emptyList();
                    if (role != null && !role.trim().isEmpty()) {
                        String formattedRole = role.startsWith("ROLE_") ? role : "ROLE_" + role;
                        authorities = List.of(new SimpleGrantedAuthority(formattedRole));
                    }

                    UserPrincipal principal = new UserPrincipal(userId, userEmail, role != null ? role : "");
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            principal,
                            null,
                            authorities
                    );
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            logger.warn("Application Service JWT validation failed: " + e.getMessage());
        }

        filterChain.doFilter(request, response);
    }
}
