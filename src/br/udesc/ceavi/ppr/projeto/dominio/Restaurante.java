package br.udesc.ceavi.ppr.projeto.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurante {
    private final String nome;
    private final String endereco;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public void adicionarItem(ItemCardapio item) { cardapio.add(item); }
    public List<ItemCardapio> getCardapio() { return Collections.unmodifiableList(cardapio); }
    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }

    @Override public String toString() { return nome + " - " + endereco; }
}