package com.example.login.Controller;

import com.example.login.Client.LoginClient;
import com.example.login.Modelo.Login;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/login")
@RequiredArgsConstructor
public class UsuarioController {

    private final LoginClient loginClient;

    @PostMapping
    public Mono<ResponseEntity<String>> login(@RequestBody Login login) {

        return loginClient.obtenerPorCorreo(login.getCorreo())
                .map(usuario -> {

                    if (usuario == null) {
                        return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body("Usuario no encontrado");
                    }

                    if (usuario.getContrasena().equals(login.getContrasena())) {
                        return ResponseEntity.ok("Login correcto");
                    }

                    return ResponseEntity
                            .status(HttpStatus.UNAUTHORIZED)
                            .body("Contraseña incorrecta");
                })
                .defaultIfEmpty(
                        ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body("Usuario no existe")
                );
    }
}