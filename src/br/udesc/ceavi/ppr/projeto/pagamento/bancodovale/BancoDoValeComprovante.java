package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

/** Comprovante em formato de cupom de maquininha, que espera um NSU numérico. */
class BancoDoValeComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido, ResultadoPagamento r) {
        StringBuilder sb = new StringBuilder();
        sb.append("------ BANCO DO VALE ------\n");
        sb.append("Pedido: ").append(pedido.getId()).append('\n');
        sb.append("Cliente: ").append(pedido.getCliente().getNome()).append('\n');
        sb.append("Valor: R$ ").append(r.getValor()).append('\n');
        if (r.isAprovado()) {
            sb.append("NSU: ").append(r.getCodigoTransacao()).append('\n');
            sb.append("TRANSACAO APROVADA\n");
        } else {
            sb.append("TRANSACAO NEGADA: ").append(r.getMensagem()).append('\n');
        }
        sb.append("---------------------------");
        return sb.toString();
    }
}
