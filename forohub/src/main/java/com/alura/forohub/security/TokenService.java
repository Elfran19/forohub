package com.alura.forohub.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    private String secret = "123456";

    public String generarToken(String usuario){

        try {

            Algorithm algorithm = Algorithm.HMAC256(secret);

            return JWT.create()
                    .withIssuer("forohub")
                    .withSubject(usuario)
                    .withExpiresAt(fechaExpiracion())
                    .sign(algorithm);

        } catch (Exception e) {
            throw new RuntimeException("Error al generar token");
        }
    }

    private Instant fechaExpiracion(){
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-05:00"));
    }
}