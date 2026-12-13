package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Pedido {
    private final String id;
    private final Cliente cliente;
    private final Restaurante restaurante;
    private final List<ItemPedido> itens = new ArrayList<>();

    protected Pedido(String id, Cliente cliente, Restaurante restaurante) {
        this.id = id;
        this.cliente = cliente;
        this.restaurante = restaurante;
    }

    public void adicionarItem(ItemCardapio item, int quantidade) {
        itens.add(new ItemPedido(item, quantidade));
    }

    public BigDecimal calcularSubtotal() {
        return itens.stream()
                .map(ItemPedido::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularTotal() { return calcularSubtotal().add(calcularTaxas()); }

    /** Taxa de serviço da plataforma: percentual (ex.: 0.05 = 5%) sobre o subtotal, com 2 casas decimais. */
    protected BigDecimal calcularTaxaServico(BigDecimal percentual) {
        return calcularSubtotal().multiply(percentual).setScale(2, RoundingMode.HALF_UP);
    }

    /** Cada canal define suas taxas (atendimento, entrega, serviço). */
    public abstract BigDecimal calcularTaxas();
    public abstract boolean possuiEntrega();
    public abstract String getCanal();

    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Restaurante getRestaurante() { return restaurante; }
    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
}