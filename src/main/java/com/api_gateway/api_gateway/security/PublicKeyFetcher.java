package com.api_gateway.api_gateway.security;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Component
@RequiredArgsConstructor
public class PublicKeyFetcher {

    private final PublicKeyHolder publicKeyHolder;

    @Value("${auth.service.url}")
    private String authServiceUrl;

    private final WebClient webClient = WebClient.create();

    @PostConstruct
    public void fetchPublicKey() {
        try {
            String keyBase64 = webClient
                    .get()
                    .uri(authServiceUrl + "/auth/public-key")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            byte[] decodedKey = Base64.getDecoder().decode(keyBase64);

            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");

            RSAPublicKey publicKey =
                    (RSAPublicKey) keyFactory.generatePublic(keySpec);

            publicKeyHolder.setPublicKey(publicKey);

            System.out.println(" Public key loaded successfully");

        } catch (Exception e) {
            throw new RuntimeException(" Failed to load public key from Auth Service", e);
        }
    }
}
