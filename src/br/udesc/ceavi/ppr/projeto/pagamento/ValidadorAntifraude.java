package br.udesc.ceavi.ppr.projeto.pagamento;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import java.math.BigDecimal;

/** Produto abstrato C: aplica as regras antifraude do provedor antes da cobrança. */
public interface ValidadorAntifraude {
    /** @return null se o pagamento pode seguir; caso contrário, o motivo da recusa. */
    String validar(Pedido pedido, BigDecimal valor);
}
