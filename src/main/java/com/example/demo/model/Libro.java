package com.example.demo.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data 
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor 

public class Libro extends  Material{

    private String autor;


    public Libro(String codigo, String titulo, boolean disponible, String autor){
        super(codigo, titulo, disponible);
        this.autor = autor;
    }
    
}
