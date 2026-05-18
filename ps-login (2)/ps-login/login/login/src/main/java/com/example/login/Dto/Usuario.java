package com.example.login.Dto;

import lombok.Data;

@Data
public class Usuario {

    private Long id;
    private String nombre;
    private String correo;
    private String contrasena;
    private String rut;
}