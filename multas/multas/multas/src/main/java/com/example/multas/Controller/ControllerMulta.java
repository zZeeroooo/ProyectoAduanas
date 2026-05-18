package com.example.multas.Controller;

import com.example.multas.Model.Multa;
import com.example.multas.Service.ServiceMulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/multas")


public class ControllerMulta {
@Autowired
private ServiceMulta service;

@GetMapping
    public List<Multa> listar(){
    return service.listar();
}
    @PostMapping
    public Multa guardar(@RequestBody Multa multa){
        return service.guardar(multa);
    }
@GetMapping("/{id}")
public ResponseEntity<Multa> obtener(@PathVariable Long id ){
    return service.obtener(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}



}
