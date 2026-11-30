package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class MultaCampania implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 60.0;
    }
}