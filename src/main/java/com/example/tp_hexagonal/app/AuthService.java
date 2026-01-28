package com.example.tp_hexagonal.app;

import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class AuthService {

    private final JwtEncoder jwtEncoder;

    public AuthService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String login(String username, String password) {
        // 1. Vérification des credentials (Mock pour l'instant)
        System.out.println("AuthService.login called");
        System.out.println("   Username received: '" + username + "' (length: "
                + (username != null ? username.length() : "null") + ")");
        System.out.println("   Password received: '" + password + "' (length: "
                + (password != null ? password.length() : "null") + ")");
        System.out.println("   Username equals 'admin': " + ("admin".equals(username)));
        System.out.println("   Password equals 'password': " + ("password".equals(password)));

        if (!"admin".equals(username) || !"password".equals(password)) {
            System.out.println("Credentials mismatch!");
            throw new RuntimeException("Bad credentials");
        }

        System.out.println("Credentials valid!");

        // 2. Création des Claims
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plus(1, ChronoUnit.HOURS))
                .subject(username)
                .claim("roles", List.of("ADMIN"))
                .build();

        // 3. Signature et retour du token
        String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        System.out.println("   Token generated: " + token.substring(0, Math.min(50, token.length())) + "...");
        return token;
    }
}
