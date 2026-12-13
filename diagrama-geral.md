# Diagrama de classes geral — RangoJá (Entrega 1)

Visão do sistema inteiro na v1.0: domínio, Singleton (RF03), Factory Method (RF04) e Abstract Factory (RF05).
Os diagramas detalhados de cada padrão estão em `docs/padroes.md`.

```mermaid
classDiagram
    direction TB

    %% ===== Domínio (RF01, RF02) =====
    class Categoria {
        <<enumeration>>
        LANCHE
        PIZZA
        PRATO_FEITO
        BEBIDA
        SOBREMESA
    }
    class ItemCardapio {
        -nome: String
        -descricao: String
        -preco: BigDecimal
        -categoria: Categoria
        -tempoPreparoMin: int
    }
    class Restaurante {
        -nome: String
        -endereco: String
        +adicionarItem(ItemCardapio)
        +getCardapio() List~ItemCardapio~
    }
    class CatalogoRestaurantes {
        +cadastrar(Restaurante)
        +listar() List~Restaurante~
    }
    class Cliente {
        -nome: String
        -telefone: String
        -endereco: String
    }
    class Entregador {
        -codigo: long
        -nome: String
    }
    class ItemPedido {
        -quantidade: int
        +calcularSubtotal() BigDecimal
    }
    class Pedido {
        <<abstract>>
        -id: String
        +adicionarItem(ItemCardapio, int)
        +calcularSubtotal() BigDecimal
        +calcularTotal() BigDecimal
        +calcularTaxas()* BigDecimal
        +possuiEntrega()* boolean
        +getCanal()* String
    }
    class PedidoApp
    class PedidoBalcao
    class PedidoTelefone

    CatalogoRestaurantes o-- Restaurante
    Restaurante *-- ItemCardapio
    ItemCardapio --> Categoria
    Pedido *-- ItemPedido
    ItemPedido --> ItemCardapio
    Pedido --> Cliente
    Pedido --> Restaurante
    Pedido <|-- PedidoApp
    Pedido <|-- PedidoBalcao
    Pedido <|-- PedidoTelefone

    %% ===== Singleton (RF03) =====
    class ConfiguracaoPlataforma {
        <<Singleton>>
        -INSTANCIA$ ConfiguracaoPlataforma
        -taxaServicoPercentual: BigDecimal
        -raioMaximoEntregaKm: BigDecimal
        +getInstance()$ ConfiguracaoPlataforma
    }
    class GeradorIdPedido {
        <<Singleton>>
        -INSTANCIA$ GeradorIdPedido
        -contador: AtomicInteger
        +getInstance()$ GeradorIdPedido
        +proximoId() String
    }

    %% ===== Factory Method (RF04) =====
    class CriadorPedido {
        <<abstract>>
        +criarPedido(Cliente, Restaurante) Pedido
        #validarCliente(Cliente)
        #instanciarPedido(String, Cliente, Restaurante)* Pedido
    }
    class CriadorPedidoApp
    class CriadorPedidoBalcao
    class CriadorPedidoTelefone

    CriadorPedido <|-- CriadorPedidoApp
    CriadorPedido <|-- CriadorPedidoBalcao
    CriadorPedido <|-- CriadorPedidoTelefone
    CriadorPedido --> ConfiguracaoPlataforma : injetada
    CriadorPedido --> GeradorIdPedido : injetado
    CriadorPedidoApp ..> PedidoApp : cria
    CriadorPedidoBalcao ..> PedidoBalcao : cria
    CriadorPedidoTelefone ..> PedidoTelefone : cria

    %% ===== Abstract Factory (RF05) =====
    class ProvedorPagamentoFactory {
        <<interface>>
        +criarProcessador() ProcessadorPagamento
        +criarGeradorComprovante() GeradorComprovante
        +criarValidadorAntifraude() ValidadorAntifraude
    }
    class PagFacilFactory
    class BancoDoValeFactory
    class ProcessadorPagamento {
        <<interface>>
    }
    class GeradorComprovante {
        <<interface>>
    }
    class ValidadorAntifraude {
        <<interface>>
    }
    class ServicoPagamento {
        +pagar(Pedido) String
    }
    class ResultadoPagamento

    ProvedorPagamentoFactory <|.. PagFacilFactory
    ProvedorPagamentoFactory <|.. BancoDoValeFactory
    ServicoPagamento --> ProvedorPagamentoFactory : injetada
    ServicoPagamento ..> Pedido : paga
    ProvedorPagamentoFactory ..> ProcessadorPagamento : cria
    ProvedorPagamentoFactory ..> GeradorComprovante : cria
    ProvedorPagamentoFactory ..> ValidadorAntifraude : cria
    ProcessadorPagamento ..> ResultadoPagamento

    %% ===== Ponto de composição =====
    class Main {
        +main(String[])$
    }
    Main ..> ConfiguracaoPlataforma : getInstance()
    Main ..> GeradorIdPedido : getInstance()
    Main ..> CriadorPedido : monta
    Main ..> ServicoPagamento : monta
    Main ..> CatalogoRestaurantes : usa
```

## Como ler
- **`Main` é o único ponto que chama `getInstance()`.** Ele monta os criadores e o serviço de pagamento,
  passando as dependências pelo construtor. Nenhuma outra classe acessa os Singletons diretamente.
- **Factory Method:** cada `CriadorPedido*` decide qual subclasse de `Pedido` instanciar. As regras de cada canal
  ficam nas subclasses: balcão sem entrega, telefone com taxa de atendimento.
- **Abstract Factory:** o `ServicoPagamento` só conhece interfaces. A fábrica concreta garante que processador,
  comprovante e antifraude sejam do mesmo provedor.
- `Entregador` já faz parte do domínio, mas só começa a ser usado na E2, com o rastreamento via Adapter.
