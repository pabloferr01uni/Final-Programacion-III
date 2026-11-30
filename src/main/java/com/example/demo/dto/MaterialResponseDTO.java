package com.example.demo.dto;

import lombok.Data;

@Data
public class MaterialResponseDTO {

    private String codigo;
    private String titulo;
    private boolean disponible;
    private String tipo;
    private String detalleExtra;
}