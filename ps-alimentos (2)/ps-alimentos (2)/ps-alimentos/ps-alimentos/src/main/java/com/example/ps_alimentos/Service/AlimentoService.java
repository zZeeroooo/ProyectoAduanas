package com.example.ps_alimentos.Service;

import com.example.ps_alimentos.Model.Alimento;
import com.example.ps_alimentos.Repository.AlimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentoService {
    @Autowired
    private AlimentoRepository repository;

    public List<Alimento> listar(){

             return repository.findAll();
    }
    public Optional<Alimento> obtener(Long id){
        return repository.findById(id);
    }

    public Alimento guardar(Alimento alimento){
        return repository.save(alimento);
    }
}
