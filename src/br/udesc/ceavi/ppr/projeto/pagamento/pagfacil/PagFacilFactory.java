package br.udesc.ceavi.ppr.projeto.pagamento.pagfacil;

import br.udesc.ceavi.ppr.projeto.pagamento.*;

/** Fábrica concreta 1: família de objetos do provedor PagFácil (carteira digital / Pix). */
public class PagFacilFactory implements ProvedorPagamentoFactory {
    @Override public String getNomeProvedor() { return "PagFácil"; }
    @Override public ProcessadorPagamento criarProcessador() { return new PagFacilProcessador(); }
    @Override public GeradorComprovante criarGeradorComprovante() { return new PagFacilComprovante(); }
    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new PagFacilAntifraude(); }
}
