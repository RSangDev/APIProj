package com.exemplo;

import com.exemplo.config.AppConfig;
import com.exemplo.facade.FreteFacade;
import com.exemplo.http.FreteHandler;
import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;

public class Main 
{
    public static void main(String[] args) throws Exception 
    {
        int porta = AppConfig.getInstance().getPorta();
        FreteFacade facade = new FreteFacade();

        HttpServer server = HttpServer.create(new InetSocketAddress(porta), 0);
        server.createContext("/frete", new FreteHandler(facade));
        server.start();

        System.out.println("API rodando em http://localhost:" + porta + "/frete");
        System.out.println("Tipos: " + facade.tiposDisponiveis());
    }
}
