package com.GroupFutureSync.FutureSync.controller;

import com.GroupFutureSync.FutureSync.Security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Endpoint para obtener el token de acceso")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Iniciar sesión", description = "Usa admin/12345 para obtener tu token")
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.get("username");
        String password = credenciales.get("password");

        // Simulación de validación (Aquí iría la consulta a la BD)
        if ("admin".equals(username) && "12345".equals(password)) {
            String token = jwtUtil.generarToken(username);
            return Map.of("token", token);
        }

        throw new RuntimeException("Usuario o contraseña incorrectos");
    }
}
