package com.example.demo.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
  
@Data 
@EqualsAndHashCode (callSuper = true)
@NoArgsConstructor 

public class SocioPremium extends  Socio{
    
    public SocioPremium (int id, String nombre){
    super(id,nombre);
    }

    @Override 
    public double aplicarBeneficio(double monto){
        return monto*0.5;
    }
}