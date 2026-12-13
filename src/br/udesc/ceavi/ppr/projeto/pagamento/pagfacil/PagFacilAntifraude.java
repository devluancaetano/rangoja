package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;
import java.math.BigDecimal;

/** Regra PagFácil: Pix de no máximo R$ 500,00 por pedido. */
class PagFacilAntifraude implements ValidadorAntifraude {
    private static final BigDecimal LIMITE = new BigDecimal("500.00");

    @Override
    public String validar(Pedido pedido, BigDecimal valor) {
        if (valor.compareTo(LIMITE) > 0) {
            return "valor acima do limite Pix de R$ " + LIMITE;
        }
        return null;
    }
}
