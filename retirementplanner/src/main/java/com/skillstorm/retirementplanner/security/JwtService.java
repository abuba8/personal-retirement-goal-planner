package com.skillstorm.retirementplanner.security;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    /**
     * Verifies JWTs issued by the retirementUser service (shared HMAC secret).
     * This service has no local user store, so unlike retirementUser's JwtService
     * there's no generateToken()/isTokenValid(token, UserDetails) here - a
     * verified signature plus an unexpired token is all there is to check.
     */

    @Value("${security.jwt.secret-key}")
    private String secretKey;

    /**
     * extractUserId:
     * pulls the numeric user id out of the token's "userId" claim
     * (retirementUser embeds this at login time so services with no local
     * user table can authenticate requests without a lookup).
     */
    public Long extractUserId(String token) {
        return extractClaim(token, claims -> claims.get("userId", Long.class));
    }

    /**
     * isTokenValid:
     * signature is already verified by the time claims are parsed, so all
     * that's left to check here is expiration.
     */
    public boolean isTokenValid(String token) {
        return !isTokenExpired(token);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
