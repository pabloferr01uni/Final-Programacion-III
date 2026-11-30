package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 

public abstract class Material {
    private  String codigo;
    private String titulo;
    private  boolean disponible;
}
