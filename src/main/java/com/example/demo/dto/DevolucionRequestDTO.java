package com.example.demo.dto;

import lombok.Data;

@Data 

public class DevolucionRequestDTO {
    
    private String codigoMaterial;
    private int idSocio;
    private int diasAtraso;
    private String estrategia;

}
