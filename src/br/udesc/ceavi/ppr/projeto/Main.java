package br.udesc.ceavi.ppr.projeto;

import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá, RangoJá!");

        CatalogoRestaurantes catalogo = new CatalogoRestaurantes();
        Restaurante r = new Restaurante("Lanchonete do Vale", "Rua XV, Ibirama");
        r.adicionarItem(new ItemCardapio("X-Salada", "Pão, carne, salada", new BigDecimal("22.90"), Categoria.LANCHE, 15));
        r.adicionarItem(new ItemCardapio("Refri lata", "350ml", new BigDecimal("6.00"), Categoria.BEBIDA, 1));
        catalogo.cadastrar(r);
        r.getCardapio().forEach(System.out::println);

        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        System.out.println("Taxa de serviço: " + config.getTaxaServicoPercentual());
        System.out.println(gerador.proximoId()); // PED-000001
        System.out.println(gerador.proximoId()); // PED-000002
        System.out.println("Mesma instância? " + (config == ConfiguracaoPlataforma.getInstance()));
    }
}