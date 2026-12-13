package br.udesc.ceavi.ppr.projeto.pagamento;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import java.math.BigDecimal;

/** Produto abstrato A: efetua a cobrança no provedor. */
public interface ProcessadorPagamento {
    ResultadoPagamento processar(Pedido pedido, BigDecimal valor);
}
