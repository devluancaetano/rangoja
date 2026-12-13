package br.udesc.ceavi.ppr.projeto.fabrica;

import br.udesc.ceavi.ppr.projeto.dominio.Pedido;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.Cliente;
import br.udesc.ceavi.ppr.projeto.dominio.ItemPedido;
import br.udesc.ceavi.ppr.projeto.dominio.Restaurante;

import java.util.List;

public abstract class CriadorPedido {
    private final GeradorIdPedido gerador;
    private final ConfiguracaoPlataforma configuracao;

    protected CriadorPedido(GeradorIdPedido gerador, ConfiguracaoPlataforma configuracao) {
        this.gerador = gerador;
        this.configuracao = configuracao;
    }

    public final Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        if (cliente == null || restaurante == null) {
            throw new IllegalArgumentException("Cliente e restaurante são obrigatórios");
        }
        validarCliente(cliente); // antes de gerar o ID, para uma recusa não "queimar" um número
        return instanciarPedido(gerador.proximoId(), cliente, restaurante);
    }

    /** Cria o pedido já com os itens (um ou mais). */
    public final Pedido criarPedido(Cliente cliente, Restaurante restaurante, List<ItemPedido> itens) {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter ao menos um item");
        }
        Pedido pedido = criarPedido(cliente, restaurante);
        itens.forEach(i -> pedido.adicionarItem(i.getItem(), i.getQuantidade()));
        return pedido;
    }


    protected void validarCliente(Cliente cliente) { }

    /** Factory Method: cada canal decide qual Pedido concreto instanciar. */
    protected abstract Pedido instanciarPedido(String id, Cliente cliente, Restaurante restaurante);

    protected ConfiguracaoPlataforma getConfiguracao() { return configuracao; }
}
