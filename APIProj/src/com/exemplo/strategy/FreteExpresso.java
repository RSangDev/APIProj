package com.exemplo.strategy;

public class FreteExpresso implements FreteStrategy 
{
    @Override public String tipo() 
    {
    	return "expresso"; 
    }

    @Override public double calcular(double pesoKg, double distanciaKm) 
    {
        return 15.0 + (1.20 * pesoKg) + (0.03 * distanciaKm);
    }
}
