package com.skillstorm.retirementplanner.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import jakarta.servlet.DispatcherType;

import com.skillstorm.retirementplanner.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // enables preauthorize for admin roles/responsibilities
public class SecurityConfiguration {
    /**
     * It is the central security policy file that defines who can hit what, makes the app stateless, and plugs in our JWT filter.
     *
     * Beans:
     * - securityFilterChain(http): every endpoint here requires authentication
     *
     * Key choices:
     * - CSRF disabled (we use header tokens, not cookies)
     * - STATELESS sessions (each request carries its own JWT)
     * - CORS is handled centrally at the gateway, not here (this service is never called directly by a browser)
     * - no AuthenticationProvider: this service only verifies JWTs issued by retirementUser,
     *   it never checks a username/password itself
     * - JwtAuthenticationFilter runs before UsernamePasswordAuthenticationFilter
     */
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // parameterized constructor
    public SecurityConfiguration(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    /**
     * builds the HTTP security rules for the whole app.
     *
     * args:
     * - HttpSecurity http: the security builder
     *
     * returns:
     * - SecurityFilterChain: the configured chain
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()   // <-- was getting 403 on all bad requests, this fixes
                        .anyRequest().authenticated())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}