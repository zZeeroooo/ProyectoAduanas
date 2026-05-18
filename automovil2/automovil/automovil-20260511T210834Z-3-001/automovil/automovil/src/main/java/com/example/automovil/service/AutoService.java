package com.example.automovil.service;

import com.example.automovil.model.Auto;
import com.example.automovil.repository.AutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutoService {

    @Autowired
    private AutoRepository repository;

    public List<Auto> lista(){
        return repository.findAll();
    }

    public Optional<Auto> obtener(Long id){
        return repository.findById(id);
    }
}
