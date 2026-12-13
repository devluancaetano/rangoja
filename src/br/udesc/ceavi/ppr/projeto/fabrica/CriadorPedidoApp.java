package br.udesc.ceavi.ppr.projeto.fabrica;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.dominio.PedidoApp;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.Cliente;
import br.udesc.ceavi.ppr.projeto.dominio.Restaurante;

public class CriadorPedidoApp extends CriadorPedido {
    public CriadorPedidoApp(GeradorIdPedido gerador, ConfiguracaoPlataforma configuracao) {
        super(gerador, configuracao);
    }

    @Override
    protected void validarCliente(Cliente cliente) {
        if (vazio(cliente.getEndereco())) {
            throw new IllegalArgumentException("Pedido pelo aplicativo exige endereço de entrega");
        }
    }

    @Override
    protected Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoApp(id, cliente, restaurante, getConfiguracao().getTaxaServicoPercentual());
    }

    private static boolean vazio(String s) { return s == null || s.isBlank(); }

}
