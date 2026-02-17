package org.generation.pandevs.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class jwtFIlter extends OncePerRequestFilter {
    // Inyección de jwtUtil
    private final JwtUtil jwtUtil;

    @Autowired
    public jwtFIlter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

//SObreescribir toFIlterInternal
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        // 1. Obtener el header "Authorization" de la solicitud
        String authHeader = request.getHeader("Authorization");

    }


    // 6. Asociar el objeto de Authentication al parámetro 'request'
    // del método doFilterInternal
    authentication.setDetails(
            new WebAuthenticationDetailsSource().buildDetails(request)
    );






}
