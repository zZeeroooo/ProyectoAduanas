package com.example.Documentos.service;

import com.example.Documentos.model.Documentos;
import com.example.Documentos.repository.DocumentosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentoService {

    @Autowired
    private DocumentosRepository repository;

    public Documentos save (Documentos documentos){
        return repository.save(documentos);
    }

    public List<Documentos> listar(){
        return repository.findAll();
    }
}
