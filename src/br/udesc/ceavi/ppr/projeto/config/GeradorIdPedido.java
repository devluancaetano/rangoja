package br.udesc.ceavi.ppr.projeto.config;

import java.util.concurrent.atomic.AtomicInteger;

public final class GeradorIdPedido {
    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();
    private final AtomicInteger contador = new AtomicInteger(0);

    private GeradorIdPedido() { }

    public static GeradorIdPedido getInstance() { return INSTANCIA; }

    public String proximoId() {
        return String.format("PED-%06d", contador.incrementAndGet());
    }
}