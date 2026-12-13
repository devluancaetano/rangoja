package br.udesc.ceavi.ppr.projeto;

import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.*;
import br.udesc.ceavi.ppr.projeto.fabrica.*;
import java.math.BigDecimal;
import java.util.List;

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

        // --- RF04: Factory Method — um criador por canal de venda ---
        System.out.println("\n=== Pedidos por canal (Factory Method) ===");
        Cliente maria = new Cliente("Maria", "47 99999-0000", "Rua das Flores, 10, Ibirama");
        List<CriadorPedido> criadores = List.of(
                new CriadorPedidoApp(gerador, config),
                new CriadorPedidoBalcao(gerador, config),
                new CriadorPedidoTelefone(gerador, config));
        for (CriadorPedido criador : criadores) {
            Pedido p = criador.criarPedido(maria, r);
            p.adicionarItem(r.getCardapio().get(0), 2);
            p.adicionarItem(r.getCardapio().get(1), 1);
            exibir(p);
        }

        System.out.println("\n--- Regra do canal: pedido por telefone exige endereço ---");
        Cliente semEndereco = new Cliente("João", "47 98888-0000", "");
        try {
            new CriadorPedidoTelefone(gerador, config).criarPedido(semEndereco, r);
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado: " + e.getMessage());
        }
        Pedido balcao = new CriadorPedidoBalcao(gerador, config).criarPedido(semEndereco, r);
        System.out.println("No balcão o mesmo cliente é aceito: " + balcao.getId());
    }
    private static void exibir(Pedido p) {
        System.out.printf("%s [%s] entrega=%s subtotal=R$ %s taxas=R$ %s total=R$ %s%n",
                p.getId(), p.getCanal(), p.possuiEntrega() ? "sim" : "não",
                p.calcularSubtotal(), p.calcularTaxas(), p.calcularTotal());
    }
    }
