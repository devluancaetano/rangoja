package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;
import java.math.BigDecimal;

/**
 * Regras Banco do Vale: o cliente precisa ter telefone cadastrado
 * e cada transação de cartão é limitada a R$ 300,00.
 */
class BancoDoValeAntifraude implements ValidadorAntifraude {
    private static final BigDecimal LIMITE = new BigDecimal("300.00");

    @Override
    public String validar(Pedido pedido, BigDecimal valor) {
        String telefone = pedido.getCliente().getTelefone();
        if (telefone == null || telefone.isBlank()) {
            return "cliente sem telefone cadastrado";
        }
        if (valor.compareTo(LIMITE) > 0) {
            return "valor acima do limite de R$ " + LIMITE + " por transação";
        }
        return null;
    }
}
