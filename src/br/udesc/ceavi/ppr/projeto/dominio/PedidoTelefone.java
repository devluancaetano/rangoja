package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;

public class PedidoTelefone extends Pedido{
    public static final BigDecimal TAXA_ATENDIMENTO = new BigDecimal("3.00");

    private final BigDecimal taxaServicoPercentual;

    public PedidoTelefone(String id, Cliente cliente, Restaurante restaurante, BigDecimal taxaServicoPercentual) {
        super(id, cliente, restaurante);
        this.taxaServicoPercentual = taxaServicoPercentual;
    }

    @Override public BigDecimal calcularTaxas() {
        return calcularTaxaServico(taxaServicoPercentual).add(TAXA_ATENDIMENTO);
    }
    @Override public boolean possuiEntrega() { return true; }
    @Override public String getCanal() { return "TELEFONE"; }
}
