package com.exemplo.strategy;

public class FreteRetirada implements FreteStrategy 
{
    @Override public String tipo() 
    { 
    	return "retirada"; 
    }

    @Override public double calcular(double pesoKg, double distanciaKm) 
    {
        return 0.0;
    }
}
