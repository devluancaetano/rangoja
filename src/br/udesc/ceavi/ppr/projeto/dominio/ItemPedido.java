package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;

public class ItemPedido {
    private final ItemCardapio item;
    private final int quantidade;

    public ItemPedido(ItemCardapio item, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        this.item = item;
        this.quantidade = quantidade;
    }

    public BigDecimal calcularSubtotal() {
        return item.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }
    public ItemCardapio getItem() { return item; }
    public int getQuantidade() { return quantidade; }
}