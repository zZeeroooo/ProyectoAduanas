package com.example.AduanasFronterizas.controller;

import com.example.AduanasFronterizas.model.Frontera;
import com.example.AduanasFronterizas.service.FronteraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/frontera")
public class FronteraController {

    @Autowired
    private FronteraService service;

    @GetMapping
    public List<Frontera> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Frontera> obtener(@PathVariable Long id){
        return service.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
