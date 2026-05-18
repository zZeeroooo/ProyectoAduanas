package com.example.inspecciones.Service;

import com.example.inspecciones.Model.Inspeccion;
import com.example.inspecciones.Repository.InspeccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InspeccionService {
    @Autowired
    private InspeccionRepository repository;

    public List<Inspeccion>listar(){
        return repository.findAll();


    }

    public Optional<Inspeccion> obtener(Long id){
        return repository.findById(id);
    }
    public Inspeccion guardar(Inspeccion inspeccion){
        return repository.save(inspeccion);
    }
}
