package com.exemplo.strategy;

public class FreteEconomico implements FreteStrategy 
{
    @Override public String tipo() 
    {
    	return "economico"; 
    }

    @Override public double calcular(double pesoKg, double distanciaKm) 
    {
        return 5.0 + (0.50 * pesoKg) + (0.01 * distanciaKm);
    }
}
