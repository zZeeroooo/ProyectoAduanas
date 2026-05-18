package com.example.automovil.controller;

import com.example.automovil.model.Auto;
import com.example.automovil.service.AutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/autos")
public class AutoController {

    @Autowired
    private AutoService service;

    @GetMapping
    private List<Auto> listar(){
        return service.lista();
    }

    @GetMapping("/{id}")
    private ResponseEntity<Auto> obtener(@PathVariable Long id){
        return service.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
