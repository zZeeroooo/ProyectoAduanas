package com.example.login.Service;

import com.example.login.Modelo.Login;
import com.example.login.Repository.LoginRepository;
import org.aspectj.apache.bcel.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginService {
@Autowired
private LoginRepository repository;

public Login save(Login login){
    return repository.save(login);
}
public List<Login> listar(){
    return repository.findAll();
}
}
