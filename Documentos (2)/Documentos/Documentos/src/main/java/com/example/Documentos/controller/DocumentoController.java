package com.example.Documentos.controller;


import com.example.Documentos.client.DocumentoClient;
import com.example.Documentos.model.Documentos;
import com.example.Documentos.service.DocumentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Documentos")
@RequiredArgsConstructor
public class DocumentoController {

    private final DocumentoClient documentoClient;
    @Autowired
    private final DocumentoService documentoService;


    @PostMapping
    public Mono<ResponseEntity<Documentos>> crearDocumento (@RequestBody Documentos documentos){
        return documentoClient.obtenerDocumento(documentos.getAuto_id())
                .map(documentos1 -> {
                    Documentos guardado = documentoService.save(documentos1);
                    return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
                });
    }

    @GetMapping
    public List<Documentos> listar(){
        return documentoService.listar();
    }
}
