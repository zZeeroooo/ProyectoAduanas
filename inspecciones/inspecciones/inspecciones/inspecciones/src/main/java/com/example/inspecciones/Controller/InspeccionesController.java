package com.example.inspecciones.Controller;


import com.example.inspecciones.Model.Inspeccion;
import com.example.inspecciones.Repository.InspeccionRepository;
import com.example.inspecciones.Service.InspeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inspecciones")
public class InspeccionesController {

    @Autowired
    private InspeccionService service;

    @GetMapping
    public List<Inspeccion> listar() {
        return service.listar();

    }

    @GetMapping("/{id}")
    public ResponseEntity<Inspeccion> obtener(@PathVariable Long id) {
        return service.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Inspeccion guardar(@RequestBody Inspeccion inspeccion){
        return service.guardar(inspeccion);
    }
}
