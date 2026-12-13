package br.udesc.ceavi.ppr.projeto.pagamento;

/**
 * Abstract Factory (RF05).
 * Cada provedor de pagamento implementa esta interface e cria uma FAMÍLIA de objetos
 * que foram feitos para trabalhar juntos: processador, gerador de comprovante e antifraude.
 * Quem usa a fábrica (ServicoPagamento) não conhece nenhuma classe concreta de provedor.
 */
public interface ProvedorPagamentoFactory {
    String getNomeProvedor();
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarGeradorComprovante();
    ValidadorAntifraude criarValidadorAntifraude();
}
