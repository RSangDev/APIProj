package com.exemplo.http;

import com.exemplo.facade.FreteFacade;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** GET /frete?tipo=expresso&peso=2.5&distancia=300 */
public class FreteHandler implements HttpHandler 
{

    private final FreteFacade facade;

    public FreteHandler(FreteFacade facade) 
    { 
    	this.facade = facade;
    }

    @Override
    public void handle(HttpExchange ex) throws IOException 
    {
        if (!"GET".equals(ex.getRequestMethod())) 
        {
            responder(ex, 405, "{\"erro\":\"metodo nao permitido\"}");
            return;
        }
        try {
            Map<String, String> q = parseQuery(ex.getRequestURI().getRawQuery());
            var r = facade.calcular(
                q.get("tipo"),
                Double.parseDouble(q.getOrDefault("peso", "0")),
                Double.parseDouble(q.getOrDefault("distancia", "0")));
            responder(ex, 200, String.format(Locale.US,
                "{\"tipo\":\"%s\",\"valor\":%.2f,\"moeda\":\"%s\"}", r.tipo(), r.valor(), r.moeda()));
        } catch (NumberFormatException e) {
            responder(ex, 400, "{\"erro\":\"peso/distancia devem ser numericos\"}");
        } catch (IllegalArgumentException e) {
            responder(ex, 400, "{\"erro\":\"" + e.getMessage() + "\"}");
        }
    }

    private Map<String, String> parseQuery(String raw) 
    {
        Map<String, String> map = new HashMap<>();
        if (raw == null) return map;
        for (String par : raw.split("&")) 
        {
            String[] kv = par.split("=", 2);
            if (kv.length == 2) map.put(kv[0], kv[1]);
        }
        return map;
    }

    private static void responder(HttpExchange ex, int status, String json) throws IOException 
    {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(status, bytes.length);
        try (var os = ex.getResponseBody()) { os.write(bytes); }
    }
}
