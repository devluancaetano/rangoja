package br.udesc.ceavi.ppr.projeto.fabrica;

import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.Cliente;
import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.dominio.PedidoBalcao;
import br.udesc.ceavi.ppr.projeto.dominio.Restaurante;

public class CriadorPedidoBalcao extends CriadorPedido{
    public CriadorPedidoBalcao(GeradorIdPedido gerador, ConfiguracaoPlataforma configuracao) {
        super(gerador, configuracao);
    }

    @Override
    protected Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoBalcao(id, cliente, restaurante); // sem entrega: endereço não é exigido
    }
}
