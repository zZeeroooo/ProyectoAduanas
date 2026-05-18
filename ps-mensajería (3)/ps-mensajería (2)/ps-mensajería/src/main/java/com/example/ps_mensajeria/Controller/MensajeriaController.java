package com.example.ps_mensajeria.Controller;

import com.example.ps_mensajeria.Model.Mensajeria;
import com.example.ps_mensajeria.Service.MensajeriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Mensajeria")
public class MensajeriaController {
    @Autowired
    private MensajeriaService service;

    @GetMapping
    public List<Mensajeria> listar(){
    return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mensajeria> obtener(@PathVariable Long id ){
        return service.obtener(id)
                .map(ResponseEntity :: ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @PostMapping
    private Mensajeria guardar(@RequestBody Mensajeria mensajeria){
        return service.guardar(mensajeria);
    }

}

