package br.udesc.ceavi.ppr.projeto;

import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.dominio.*;
import br.udesc.ceavi.ppr.projeto.fabrica.*;
import br.udesc.ceavi.ppr.projeto.pagamento.ProvedorPagamentoFactory;
import br.udesc.ceavi.ppr.projeto.pagamento.ServicoPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.bancodovale.BancoDoValeFactory;
import br.udesc.ceavi.ppr.projeto.pagamento.pagfacil.PagFacilFactory;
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
        demonstrarPagamentos(r, new CriadorPedidoApp(gerador, config), new CriadorPedidoBalcao(gerador, config));
        demonstrarAlteracaoConfiguracao(r, config, gerador);
    }

    /** RF03 — a configuração global pode ser alterada em tempo de execução e vale para os próximos pedidos. */
    private static void demonstrarAlteracaoConfiguracao(Restaurante r, ConfiguracaoPlataforma config, GeradorIdPedido gerador) {
        System.out.println("\n=== RF03: Alterando a configuração global (Singleton) ===");
        Cliente carlos = new Cliente("Carlos", "47 96666-0000", "Rua Itajaí, 50, Ibirama");
        CriadorPedido app = new CriadorPedidoApp(gerador, config);

        Pedido antes = app.criarPedido(carlos, r);
        antes.adicionarItem(r.getCardapio().get(0), 2);
        System.out.println("Taxa atual: " + config.getTaxaServicoPercentual());
        exibir(antes);

        config.setTaxaServicoPercentual(new BigDecimal("0.08"));
        config.setRaioMaximoEntregaKm(new BigDecimal("15"));
        System.out.println("Nova taxa: " + config.getTaxaServicoPercentual()
                + " | Novo raio máximo: " + config.getRaioMaximoEntregaKm() + " km");

        Pedido depois = app.criarPedido(carlos, r);
        depois.adicionarItem(r.getCardapio().get(0), 2);
        exibir(depois);
    }

    /** RF05 — Abstract Factory: o mesmo ServicoPagamento funciona com qualquer provedor. */
    private static void demonstrarPagamentos(Restaurante r, CriadorPedido app, CriadorPedido balcao) {
        System.out.println("\n=== RF05: Pagamento por provedores (Abstract Factory) ===");
        Cliente ana = new Cliente("Ana", "47 97777-0000", "Rua das Palmeiras, 10, Ibirama");
        ItemCardapio xSalada = r.getCardapio().get(0);
        ItemCardapio refri = r.getCardapio().get(1);

        Pedido pedido1 = app.criarPedido(ana, r);
        pedido1.adicionarItem(xSalada, 2);
        pedido1.adicionarItem(refri, 2);

        Pedido pedido2 = balcao.criarPedido(ana, r);
        pedido2.adicionarItem(xSalada, 1);

        // Pedido grande (R$ 360,68 com taxa): passa no limite do PagFácil (R$ 500), mas não no do Banco do Vale (R$ 300)
        Pedido pedidoGrande = app.criarPedido(ana, r);
        pedidoGrande.adicionarItem(xSalada, 15);

        ProvedorPagamentoFactory pagFacil = new PagFacilFactory();
        ProvedorPagamentoFactory bancoDoVale = new BancoDoValeFactory();

        System.out.println(new ServicoPagamento(pagFacil).pagar(pedido1));
        System.out.println(new ServicoPagamento(bancoDoVale).pagar(pedido2));
        // Banco do Vale recusa pelo antifraude; o cliente tenta de novo com o PagFácil, que aprova.
        System.out.println(new ServicoPagamento(bancoDoVale).pagar(pedidoGrande));
        System.out.println(new ServicoPagamento(pagFacil).pagar(pedidoGrande));
    }
    private static void exibir(Pedido p) {
        System.out.printf("%s [%s] entrega=%s subtotal=R$ %s taxas=R$ %s total=R$ %s%n",
                p.getId(), p.getCanal(), p.possuiEntrega() ? "sim" : "não",
                p.calcularSubtotal(), p.calcularTaxas(), p.calcularTotal());
    }
}
