package br.udesc.ceavi.ppr.projeto.pagamento;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import java.math.BigDecimal;

/**
 * Cliente do Abstract Factory.
 * Recebe a fábrica pelo construtor (dependência explícita) e só conversa com as interfaces.
 * Trocar de provedor = passar outra fábrica; esta classe não muda.
 * Na E2, a CheckoutFacade vai usar este serviço para a etapa de pagamento.
 */
public class ServicoPagamento {
    private final ProvedorPagamentoFactory provedor;

    public ServicoPagamento(ProvedorPagamentoFactory provedor) {
        this.provedor = provedor;
    }

    /** Fluxo: antifraude -> cobrança -> comprovante. Devolve o comprovante (ou a recusa). */
    public String pagar(Pedido pedido) {
        // Os três objetos vêm da MESMA fábrica, então são garantidamente compatíveis.
        ValidadorAntifraude antifraude = provedor.criarValidadorAntifraude();
        ProcessadorPagamento processador = provedor.criarProcessador();
        GeradorComprovante comprovante = provedor.criarGeradorComprovante();

        BigDecimal valor = pedido.calcularTotal();

        String motivoRecusa = antifraude.validar(pedido, valor);
        if (motivoRecusa != null) {
            ResultadoPagamento recusa = ResultadoPagamento.recusado(provedor.getNomeProvedor(), valor, motivoRecusa);
            return comprovante.gerar(pedido, recusa);
        }

        ResultadoPagamento resultado = processador.processar(pedido, valor);
        return comprovante.gerar(pedido, resultado);
    }
}
