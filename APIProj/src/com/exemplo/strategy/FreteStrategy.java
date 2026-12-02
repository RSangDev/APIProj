package com.exemplo.strategy;

/** STRATEGY: contrato comum para os algoritmos de cálculo de frete. */
public interface FreteStrategy 
{
    String tipo();
    double calcular(double pesoKg, double distanciaKm);
}
