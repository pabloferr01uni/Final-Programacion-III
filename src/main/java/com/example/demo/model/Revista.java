package com.example.demo.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data 
@EqualsAndHashCode (callSuper = true)
@NoArgsConstructor 

public class Revista extends Material {

    private int numeroEdicion;

    public Revista(String codigo, String titulo, boolean disponible, int numeroEdicion){
        super(codigo, titulo, disponible);
        this.numeroEdicion= numeroEdicion;
    }
    
}
