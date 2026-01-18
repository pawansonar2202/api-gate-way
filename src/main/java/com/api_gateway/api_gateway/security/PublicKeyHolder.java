package com.api_gateway.api_gateway.security;

import org.springframework.stereotype.Component;

import java.security.interfaces.RSAPublicKey;

@Component
public class PublicKeyHolder {

    private RSAPublicKey publicKey;

    public RSAPublicKey getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(RSAPublicKey publicKey) {
        this.publicKey = publicKey;
    }
}
