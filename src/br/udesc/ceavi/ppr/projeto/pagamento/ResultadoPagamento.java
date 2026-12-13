package br.udesc.ceavi.ppr.projeto.pagamento;

import java.math.BigDecimal;

/** Resultado imutável de uma tentativa de pagamento. */
public final class ResultadoPagamento {
    private final boolean aprovado;
    private final String provedor;
    private final String codigoTransacao; // formato próprio de cada provedor
    private final BigDecimal valor;
    private final String mensagem;

    private ResultadoPagamento(boolean aprovado, String provedor, String codigoTransacao,
                               BigDecimal valor, String mensagem) {
        this.aprovado = aprovado;
        this.provedor = provedor;
        this.codigoTransacao = codigoTransacao;
        this.valor = valor;
        this.mensagem = mensagem;
    }

    public static ResultadoPagamento aprovado(String provedor, String codigoTransacao, BigDecimal valor) {
        return new ResultadoPagamento(true, provedor, codigoTransacao, valor, "Pagamento aprovado");
    }

    public static ResultadoPagamento recusado(String provedor, BigDecimal valor, String motivo) {
        return new ResultadoPagamento(false, provedor, null, valor, motivo);
    }

    public boolean isAprovado() { return aprovado; }
    public String getProvedor() { return provedor; }
    public String getCodigoTransacao() { return codigoTransacao; }
    public BigDecimal getValor() { return valor; }
    public String getMensagem() { return mensagem; }
}
