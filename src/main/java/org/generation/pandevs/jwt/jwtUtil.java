package org.generation.pandevs.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.hibernate.annotations.Comment;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class jwtUtil {
    //Generar una clave secreta para firmar el JWT (HS256)
    private final SecretKey secretKey = Jwts.SIG.HS256.key().build();

    //Método para generar el JWT (como se firma, cuando se emitio, subject,expiration)

    public String generateToken(String username){
        long expiration = 1000 * 30 * 60; // 30 min = 1 800 000 ms
        return Jwts.builder()
                .signWith(secretKey)
                .issuedAt(new Date())
                .subject(username)
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .compact();
    }
    // 3. Método para leer el JWT
    // sI EL TOKEN ES VÁLIDO RETORNA UN OBJETO Claims
    //Si no, lanza una exception

    public Jws<Claims> parseToken(String token){
        return Jwts.parser()
                .verifyWith(secretKey)
                .build().parseSignedClaims(token);
    }
    //4. Método para extraer el username a partir del token
    // Si no, lanza una Exception
    public boolean isValidToken(String token){
        try{
            parseToken(token);
            return true;
        } catch (JwtException ex){
            return false;
        }

        // 5. Método para extrar el username a partir del token
        public String extractUsername(String token){
            return parseToken(token)
                    .getPayload()
                    .getSubject();
        }
    }

}

