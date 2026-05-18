package com.example.login.Client;

import com.example.login.Dto.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class LoginClient {

    private final WebClient webClient;

    public Mono<Usuario> obtenerPorCorreo(String correo){

        return webClient.get()
                .uri("/correo/{correo}", correo)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        clientResponse ->
                                Mono.error(new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Usuario no encontrado"
                                ))
                )
                .bodyToMono(Usuario.class);
    }
}