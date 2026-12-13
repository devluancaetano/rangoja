package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;

public class PedidoApp extends Pedido{
    private final BigDecimal taxaServicoPercentual;

    public PedidoApp(String id, Cliente cliente, Restaurante restaurante, BigDecimal taxaServicoPercentual) {
        super(id, cliente, restaurante);
        this.taxaServicoPercentual = taxaServicoPercentual;
    }

    @Override public BigDecimal calcularTaxas() { return calcularTaxaServico(taxaServicoPercentual); }
    @Override public boolean possuiEntrega() { return true; }
    @Override public String getCanal() { return "APLICATIVO"; }
}
