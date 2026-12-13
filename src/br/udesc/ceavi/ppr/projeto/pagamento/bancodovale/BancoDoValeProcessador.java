package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;
import java.math.BigDecimal;

/** Cobra no cartão. O Banco do Vale identifica a transação por um NSU numérico de 8 dígitos. */
class BancoDoValeProcessador implements ProcessadorPagamento {
    @Override
    public ResultadoPagamento processar(Pedido pedido, BigDecimal valor) {
        // "PED-000001" -> 000001 -> NSU 10000001 (simulação determinística)
        int numeroPedido = Integer.parseInt(pedido.getId().substring(4));
        String nsu = String.valueOf(10_000_000 + numeroPedido);
        return ResultadoPagamento.aprovado("Banco do Vale", nsu, valor);
    }
}
