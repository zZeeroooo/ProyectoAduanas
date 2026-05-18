package com.example.ProdRet.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AlimentoDTO {
    private long id;
    private String nombre;
    private String tipo;
    private Integer cantidad;
    private String unidad_medida;
    private String pais_origen;
    private LocalDate fecha_ingreso;
    private String estado;
}
