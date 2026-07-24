package com.skillstorm.retirementplanner.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {
    /**
     * SecurityUtils Class:
     * Helper for the rest of the app to find the current logged-in user's id.
     * JwtAuthenticationFilter puts the JWT's userId claim directly in as the
     * principal (no local User entity to wrap - that lives in retirementUser now).
     *
     * Methods:
     * - getCurrentUserId(): the id of the authenticated user
     */
    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof Long userId) {
            return userId;
        }

        // No authenticated user on the request.
        throw new IllegalStateException("No authenticated user found in the security context");
    }
}
