package br.udesc.ceavi.ppr.projeto.fabrica;

import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.Cliente;
import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.dominio.PedidoTelefone;
import br.udesc.ceavi.ppr.projeto.dominio.Restaurante;

public class CriadorPedidoTelefone extends CriadorPedido{
    public CriadorPedidoTelefone(GeradorIdPedido gerador, ConfiguracaoPlataforma configuracao) {
        super(gerador, configuracao);
    }

    @Override
    protected void validarCliente(Cliente cliente) {
        if (vazio(cliente.getTelefone()) || vazio(cliente.getEndereco())) {
            throw new IllegalArgumentException("Pedido por telefone exige telefone de contato e endereço de entrega");
        }
    }

    @Override
    protected Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoTelefone(id, cliente, restaurante, getConfiguracao().getTaxaServicoPercentual());
    }

    private static boolean vazio(String s) { return s == null || s.isBlank(); }
}
