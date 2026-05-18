package com.example.ps_alimentos.Controller;

import com.example.ps_alimentos.Model.Alimento;
import com.example.ps_alimentos.Service.AlimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/aliementos")
public class AlimentoController {
    @Autowired
    private AlimentoService service;

    @GetMapping
    public List<Alimento> listar(){
        return service.listar();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Alimento> obtener(@PathVariable Long id) {
        return service.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Alimento guardar(@RequestBody Alimento alimento) {
        return service.guardar(alimento);
    }


}


