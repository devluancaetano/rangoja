package br.udesc.ceavi.ppr.projeto.dominio;

public class Cliente {
    private final String nome;
    private final String telefone;
    private final String endereco;

    public Cliente(String nome, String telefone, String endereco) {
        this.nome = nome; this.telefone = telefone; this.endereco = endereco;
    }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEndereco() { return endereco; }
}