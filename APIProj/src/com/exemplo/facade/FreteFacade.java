package com.exemplo.facade;

import com.exemplo.config.AppConfig;
import com.exemplo.strategy.*;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * FACADE: interface única e simples sobre registro de estratégias,
 * validação, cálculo, arredondamento e configuração.
 * A camada HTTP só conhece esta classe.
 */
public class FreteFacade 
{

    public record Resultado(String tipo, double valor, String moeda) 
    {
    	
    }

    private final Map<String, FreteStrategy> estrategias;

    public FreteFacade() 
    {
        this.estrategias = List.<FreteStrategy>of(
                new FreteEconomico(), new FreteExpresso(), new FreteRetirada())
            .stream()
            .collect(Collectors.toMap(FreteStrategy::tipo, Function.identity()));
    }

    public Resultado calcular(String tipo, double pesoKg, double distanciaKm) 
    {
        if (pesoKg <= 0 || distanciaKm < 0) 
        {
            throw new IllegalArgumentException("peso deve ser > 0 e distancia >= 0");
        }
        FreteStrategy strategy = estrategias.get(tipo == null ? "" : tipo.toLowerCase());
        
        if (strategy == null) 
        {
            throw new IllegalArgumentException(
                "tipo invalido. Opcoes: " + String.join(", ", tiposDisponiveis()));
        }
        double valor = Math.round(strategy.calcular(pesoKg, distanciaKm) * 100.0) / 100.0;
        return new Resultado(strategy.tipo(), valor, AppConfig.getInstance().getMoeda());
    }

    public List<String> tiposDisponiveis() 
    {
        return estrategias.keySet().stream().sorted().toList();
    }
}
