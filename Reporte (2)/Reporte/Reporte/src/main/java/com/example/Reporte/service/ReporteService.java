package com.example.Reporte.service;

import com.example.Reporte.model.Reporte;
import com.example.Reporte.repository.ReporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReporteService {

    @Autowired
    private ReporteRepository repository;

    public List<Reporte> listar(){
        return repository.findAll();
    }

    public Optional<Reporte> obtener(Long id){
        return repository.findById(id);
    }
}
