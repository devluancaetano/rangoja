package br.udesc.ceavi.ppr.projeto.pagamento;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;

/** Produto abstrato B: gera o comprovante no formato do provedor. */
public interface GeradorComprovante {
    String gerar(Pedido pedido, ResultadoPagamento resultado);
}
