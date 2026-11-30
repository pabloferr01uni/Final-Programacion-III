package com.example.demo.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data 
@EqualsAndHashCode (callSuper = true)
@NoArgsConstructor 

public class SocioRegular extends  Socio{
    
    public SocioRegular(int id, String nombre){
        super(id,nombre);
    }

    @Override 
    public double aplicarBeneficio(double monto){
        return monto;
    }

}
