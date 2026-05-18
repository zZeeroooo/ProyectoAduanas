package com.example.AduanasFronterizas.service;

import com.example.AduanasFronterizas.model.Frontera;
import com.example.AduanasFronterizas.repository.FronteraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FronteraService {

    @Autowired
    private FronteraRepository repository;

    public List<Frontera> listar(){
        return repository.findAll();
    }

    public Optional<Frontera> obtener(Long id){
        return repository.findById(id);
    }


}
