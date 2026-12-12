package br.udesc.ceavi.ppr.projeto.config;

import java.math.BigDecimal;

public final class ConfiguracaoPlataforma {
    private static final ConfiguracaoPlataforma INSTANCIA = new ConfiguracaoPlataforma();

    private BigDecimal taxaServicoPercentual = new BigDecimal("0.05"); // 5%
    private BigDecimal raioMaximoEntregaKm = new BigDecimal("10");

    private ConfiguracaoPlataforma() { }

    public static ConfiguracaoPlataforma getInstance() { return INSTANCIA; }

    public synchronized BigDecimal getTaxaServicoPercentual() { return taxaServicoPercentual; }
    public synchronized void setTaxaServicoPercentual(BigDecimal v) { this.taxaServicoPercentual = v; }
    public synchronized BigDecimal getRaioMaximoEntregaKm() { return raioMaximoEntregaKm; }
    public synchronized void setRaioMaximoEntregaKm(BigDecimal v) { this.raioMaximoEntregaKm = v; }
}