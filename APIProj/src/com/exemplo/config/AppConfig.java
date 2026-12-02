package com.exemplo.config;

/**
 * SINGLETON (Initialization-on-demand holder): thread-safe, lazy e sem synchronized.
 * Centraliza as configurações da aplicação.
 */
public final class AppConfig 
{

    private final int porta;
    private final String moeda;

    private AppConfig() 
    {
        this.porta = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        this.moeda = System.getenv().getOrDefault("MOEDA", "BRL");
    }

    private static final class Holder 
    {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() 
    {
        return Holder.INSTANCE;
    }

    public int getPorta() 
    { 
    	return porta;
    }
    public String getMoeda()
    { 
    	return moeda;
    }
}
