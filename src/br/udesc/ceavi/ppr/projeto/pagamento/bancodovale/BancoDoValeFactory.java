package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.*;

/** Fábrica concreta 2: família de objetos do Banco do Vale (cartão de débito/crédito). */
public class BancoDoValeFactory implements ProvedorPagamentoFactory {
    @Override public String getNomeProvedor() { return "Banco do Vale"; }
    @Override public ProcessadorPagamento criarProcessador() { return new BancoDoValeProcessador(); }
    @Override public GeradorComprovante criarGeradorComprovante() { return new BancoDoValeComprovante(); }
    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new BancoDoValeAntifraude(); }
}
