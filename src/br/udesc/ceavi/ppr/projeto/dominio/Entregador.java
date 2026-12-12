package br.udesc.ceavi.ppr.projeto.dominio;

public class Entregador {
    private final long codigo; // a GeoTrack da E2 identifica o entregador por long
    private final String nome;

    public Entregador(long codigo, String nome) { this.codigo = codigo; this.nome = nome; }
    public long getCodigo() { return codigo; }
    public String getNome() { return nome; }
}