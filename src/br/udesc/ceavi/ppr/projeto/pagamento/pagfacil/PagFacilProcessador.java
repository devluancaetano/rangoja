package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;
import java.math.BigDecimal;

/** Cobra via Pix. O código de transação PagFácil tem o formato "PIX-<id do pedido>". */
class PagFacilProcessador implements ProcessadorPagamento {
    @Override
    public ResultadoPagamento processar(Pedido pedido, BigDecimal valor) {
        String txid = "PIX-" + pedido.getId(); // reaproveita o ID do Singleton (PED-000001)
        return ResultadoPagamento.aprovado("PagFácil", txid, valor);
    }
}
