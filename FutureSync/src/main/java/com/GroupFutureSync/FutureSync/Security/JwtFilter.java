package com.GroupFutureSync.FutureSync.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Buscamos el encabezado "Authorization"
        String authHeader = request.getHeader("Authorization");

        // 2. Verificamos que traiga el prefijo "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // Cortamos "Bearer " para quedarnos con el token

            // 3. Validamos el token con nuestra clase JwtUtil
            if (jwtUtil.validarToken(token)) {
                String username = jwtUtil.getUsernameFromToken(token);

                // 4. Si es válido, registramos al usuario en el contexto de seguridad de Spring
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        username, null, Collections.emptyList());

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // 5. Pase lo que pase, la petición sigue su camino (si no hay token, Spring Security lo detendrá más adelante)
        filterChain.doFilter(request, response);
    }
}
