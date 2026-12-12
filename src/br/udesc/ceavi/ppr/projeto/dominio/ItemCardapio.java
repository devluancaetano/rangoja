package br.udesc.ceavi.ppr.projeto.dominio;

import java.math.BigDecimal;

public class ItemCardapio {
    private final String nome;
    private final String descricao;
    private final BigDecimal preco;
    private final Categoria categoria;
    private final int tempoPreparoMin;

    public ItemCardapio(String nome, String descricao, BigDecimal preco, Categoria categoria, int tempoPreparoMin) {
        if (preco.signum() <= 0) throw new IllegalArgumentException("Preço deve ser positivo");
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.tempoPreparoMin = tempoPreparoMin;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public BigDecimal getPreco() { return preco; }
    public Categoria getCategoria() { return categoria; }
    public int getTempoPreparoMin() { return tempoPreparoMin; }

    @Override public String toString() {
        return String.format("%s (%s) - R$ %s - %d min", nome, categoria, preco, tempoPreparoMin);
    }
}