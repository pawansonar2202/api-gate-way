package com.api_gateway.api_gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.interfaces.RSAPublicKey;

@Component
@RequiredArgsConstructor
public class JwtTokenValidator {

    private final PublicKeyHolder publicKeyHolder;

    public Claims validateAndGetClaims(String token) {

        RSAPublicKey publicKey = publicKeyHolder.getPublicKey();

        if (publicKey == null) {
            throw new RuntimeException("Public key not loaded");
        }

        return Jwts.parserBuilder()
                .setSigningKey(publicKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
