package com.example.ps_mensajeria.Service;

import com.example.ps_mensajeria.Model.Mensajeria;
import com.example.ps_mensajeria.Repository.MensajeriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MensajeriaService {

    @Autowired
    private MensajeriaRepository repository;

    public List<Mensajeria> listar(){
    return repository.findAll();
    }
    public Optional<Mensajeria> obtener(Long id) {
        return repository.findById(id);
    }
    public Mensajeria guardar(Mensajeria mensajeria){
    return repository.save(mensajeria);

    }

}
