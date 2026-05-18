package com.example.ProdRet.controller;


import com.example.ProdRet.client.ProdretClient;
import com.example.ProdRet.model.Prodret;
import com.example.ProdRet.repository.ProdretRepository;
import com.example.ProdRet.service.ProdretService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Prodret")
@RequiredArgsConstructor
public class ProdretController {

    private final ProdretClient prodretClient;
    @Autowired
    private final ProdretService service;

    @PostMapping
    public Mono<ResponseEntity<Prodret>> crearProdret(@RequestBody Prodret prodret){
        return prodretClient.obtenerAlimento(prodret.getIdAlimento())
                .map(alimentoDTO -> {
                    Prodret guardado = service.save(prodret);
                    return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
                });
    }

    @GetMapping
    public List<Prodret> listar(){
        return service.listar();
    }

}
