package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;

public class PedidoBalcao extends Pedido{
    public PedidoBalcao(String id, Cliente cliente, Restaurante restaurante) {
        super(id, cliente, restaurante);
    }

    @Override public BigDecimal calcularTaxas() { return BigDecimal.ZERO; }
    @Override public boolean possuiEntrega() { return false; }
    @Override public String getCanal() { return "BALCAO"; }
}
