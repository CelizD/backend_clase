package com.GroupFutureSync.FutureSync.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
        return http
                // 1. Deshabilitamos CSRF porque nuestra API es Stateless (usamos JWT)
                .csrf(csrf -> csrf.disable())

                // 2. Configuramos la política de sesión como STATELESS (El servidor no guarda nada)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 3. Definimos las reglas de los caminos (Endpoints)
                .authorizeHttpRequests(auth -> auth
                        // Permitimos ver productos a todo el mundo
                        .requestMatchers(HttpMethod.GET, "/api/productos/**").permitAll()

                        // Permitimos el login para que puedan obtener su token
                        .requestMatchers("/api/auth/**").permitAll()

                        // IMPORTANTE: Permitir Swagger para poder documentar y probar
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                        // Cualquier otra petición (POST, PUT, DELETE) requiere estar autenticado
                        .anyRequest().authenticated()
                )

                // 4. Le decimos a Spring que use nuestro "Portero" (JwtFilter) antes del filtro por defecto
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                .build();
    }
}
