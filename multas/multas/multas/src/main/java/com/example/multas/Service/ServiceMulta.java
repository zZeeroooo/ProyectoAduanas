package com.example.multas.Service;

import com.example.multas.Model.Multa;
import com.example.multas.Repository.RepositoryMultas;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceMulta {

    @Autowired
    private RepositoryMultas repository;
    public List<Multa>listar(){
        return repository.findAll();
    }
    public Optional<Multa> obtener(Long id ){
    return repository.findById(id);
    }
    public Multa guardar(Multa multa){
        return repository.save(multa);
    }

}
