package com.example.ProdRet.service;


import com.example.ProdRet.model.AlimentoDTO;
import com.example.ProdRet.model.Prodret;
import com.example.ProdRet.repository.ProdretRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdretService {

    @Autowired
    private ProdretRepository repository;

    public Prodret save(Prodret prodret){
        return repository.save(prodret);
    }

    public List<Prodret> listar(){
        return repository.findAll();
    }


}
