package com.GroupFutureSync.FutureSync.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Generamos una llave segura aleatoria para firmar los tokens
    private final Key KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // El token durará 1 hora (3,600,000 milisegundos)
    private final long EXPIRATION_TIME = 3600000;

    // MÉTODO 1: Crear el token (El "Sello" del cine)
    public String generarToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY)
                .compact();
    }

    // MÉTODO 2: Validar si el token es auténtico
    public boolean validarToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(KEY).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false; // Si el token expiró o la firma no coincide
        }
    }

    // MÉTODO 3: Sacar el nombre del usuario del token
    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder().setSigningKey(KEY).build()
                .parseClaimsJws(token).getBody().getSubject();
    }
}
