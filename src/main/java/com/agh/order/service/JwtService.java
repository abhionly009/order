package com.agh.order.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
public class JwtService {

        @Value("${jwt.secret}")
        private String secretKey;

        private SecretKey generateKey() {
            byte[] decodedKey = Decoders.BASE64.decode(secretKey);
            return Keys.hmacShaKeyFor(decodedKey);
        }

        public Claims extractClaims(String token) {

            return Jwts.parser()
                    .verifyWith(generateKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }

        public boolean validateToken(String token) {
            try {
                extractClaims(token);
                return true;
            } catch (Exception ex) {
                return false;
            }
        }

        public String extractUsername(String token) {
            return extractClaims(token).getSubject();
        }

        public Long extractUserId(String token) {

            Object userId = extractClaims(token).get("userId");

            if (userId == null) {
                return null;
            }

            if (userId instanceof Integer) {
                return ((Integer) userId).longValue();
            }

            if (userId instanceof Long) {
                return (Long) userId;
            }

            return Long.valueOf(userId.toString());
        }
    }

