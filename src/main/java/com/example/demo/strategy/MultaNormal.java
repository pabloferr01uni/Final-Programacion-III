package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class MultaNormal implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 100.0;
    }
}