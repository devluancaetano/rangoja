package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

/** Comprovante curto, estilo notificação de app, que entende o txid "PIX-...". */
class PagFacilComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido, ResultadoPagamento r) {
        if (!r.isAprovado()) {
            return "[PagFácil] Pix NÃO realizado | pedido " + pedido.getId() + " | motivo: " + r.getMensagem();
        }
        return "[PagFácil] Pix recebido! txid " + r.getCodigoTransacao()
                + " | R$ " + r.getValor() + " | " + pedido.getRestaurante().getNome();
    }
}
