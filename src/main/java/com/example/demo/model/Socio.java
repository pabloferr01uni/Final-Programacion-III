package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 

public abstract class Socio {
    
    private  int id;
    private String nombre;

    public abstract double aplicarBeneficio(double monto);
}
