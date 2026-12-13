# Padrões de Projeto — RangoJá

<!-- As seções de Singleton (RF03) e Factory Method (RF04) são adicionadas pelos colegas responsáveis. -->

## Abstract Factory — Provedores de pagamento (RF05)

### Problema
O RangoJá precisa aceitar pagamento por mais de um provedor (PagFácil e Banco do Vale, por enquanto).
Cada provedor tem **três peças que só funcionam bem juntas**:

- um **processador**, que faz a cobrança e devolve um código de transação no formato do provedor
  (PagFácil usa o txid `PIX-PED-000001`; Banco do Vale usa um NSU numérico `10000001`);
- um **gerador de comprovante**, que sabe ler esse código e montar o comprovante no layout do provedor;
- um **validador antifraude**, com as regras do provedor (PagFácil: limite de R$ 500 por Pix;
  Banco do Vale: telefone obrigatório e limite de R$ 300 por transação).

Se o código que paga o pedido criasse essas peças diretamente (`new PagFacilProcessador()`, etc.),
teríamos dois problemas: (1) um `if/else` ou `switch` por provedor espalhado pelo sistema, que cresce a
cada provedor novo; (2) o risco de misturar peças de provedores diferentes, por exemplo, gerar um
comprovante do Banco do Vale para um txid do PagFácil.

O Abstract Factory resolve as duas coisas: cada provedor vira **uma fábrica que cria a família inteira**,
e o cliente só conhece interfaces. Escolhida a fábrica, as três peças vêm sempre do mesmo provedor.

### Participantes (caminho no código)
Pacote base: `src/br/udesc/ceavi/ppr/projeto/pagamento/`

| Papel no GoF | Classe |
|---|---|
| AbstractFactory | `pagamento/ProvedorPagamentoFactory.java` |
| ConcreteFactory 1 | `pagamento/pagfacil/PagFacilFactory.java` |
| ConcreteFactory 2 | `pagamento/bancodovale/BancoDoValeFactory.java` |
| AbstractProduct A | `pagamento/ProcessadorPagamento.java` |
| AbstractProduct B | `pagamento/GeradorComprovante.java` |
| AbstractProduct C | `pagamento/ValidadorAntifraude.java` |
| ConcreteProducts PagFácil | `pagamento/pagfacil/PagFacilProcessador.java`, `PagFacilComprovante.java`, `PagFacilAntifraude.java` |
| ConcreteProducts Banco do Vale | `pagamento/bancodovale/BancoDoValeProcessador.java`, `BancoDoValeComprovante.java`, `BancoDoValeAntifraude.java` |
| Client | `pagamento/ServicoPagamento.java` |
| Objeto de apoio | `pagamento/ResultadoPagamento.java` |

Integração com o restante do sistema:
- os produtos trabalham sobre `dominio/Pedido` (valor via `calcularTotal()`, cliente, restaurante);
- os códigos de transação reaproveitam o ID gerado pelo Singleton `config/GeradorIdPedido` (`PED-000001`);
- o `ServicoPagamento` recebe a fábrica **pelo construtor** (dependência explícita); na E2 a
  `CheckoutFacade` usará esse serviço na etapa de pagamento (RF08).

Decisões de implementação:
- os produtos concretos têm visibilidade de **pacote** (sem `public`): fora do pacote do provedor só a
  fábrica é visível, então ninguém consegue montar uma família misturada;
- adicionar um provedor novo = criar um subpacote com 1 fábrica + 3 produtos. Nenhuma classe existente
  muda (princípio Aberto/Fechado).

### Diagrama de classes
```mermaid
classDiagram
    direction LR
    class ProvedorPagamentoFactory {
        <<interface>>
        +getNomeProvedor() String
        +criarProcessador() ProcessadorPagamento
        +criarGeradorComprovante() GeradorComprovante
        +criarValidadorAntifraude() ValidadorAntifraude
    }
    class ProcessadorPagamento {
        <<interface>>
        +processar(Pedido, BigDecimal) ResultadoPagamento
    }
    class GeradorComprovante {
        <<interface>>
        +gerar(Pedido, ResultadoPagamento) String
    }
    class ValidadorAntifraude {
        <<interface>>
        +validar(Pedido, BigDecimal) String
    }
    class ServicoPagamento {
        -provedor: ProvedorPagamentoFactory
        +pagar(Pedido) String
    }
    class PagFacilFactory
    class BancoDoValeFactory
    class PagFacilProcessador
    class PagFacilComprovante
    class PagFacilAntifraude
    class BancoDoValeProcessador
    class BancoDoValeComprovante
    class BancoDoValeAntifraude

    ServicoPagamento --> ProvedorPagamentoFactory
    ProvedorPagamentoFactory <|.. PagFacilFactory
    ProvedorPagamentoFactory <|.. BancoDoValeFactory

    ProcessadorPagamento <|.. PagFacilProcessador
    ProcessadorPagamento <|.. BancoDoValeProcessador
    GeradorComprovante <|.. PagFacilComprovante
    GeradorComprovante <|.. BancoDoValeComprovante
    ValidadorAntifraude <|.. PagFacilAntifraude
    ValidadorAntifraude <|.. BancoDoValeAntifraude

    PagFacilFactory ..> PagFacilProcessador : cria
    PagFacilFactory ..> PagFacilComprovante : cria
    PagFacilFactory ..> PagFacilAntifraude : cria
    BancoDoValeFactory ..> BancoDoValeProcessador : cria
    BancoDoValeFactory ..> BancoDoValeComprovante : cria
    BancoDoValeFactory ..> BancoDoValeAntifraude : cria
```

### Alternativa descartada
**Uma única classe `Pagamento` com `switch (provedor)`** em cada operação (processar, gerar comprovante,
validar). Foi descartada porque o requisito não funcional proíbe `switch`/`if` extenso para escolher
comportamento, cada provedor novo obrigaria a mexer em três `switch` diferentes, e nada impediria
combinar o antifraude de um provedor com o comprovante de outro.

Também consideramos **três Factory Methods independentes** (um para processador, um para comprovante,
um para antifraude). Descartamos porque cada um seria escolhido separadamente, e o ponto central do RF05
é que as três peças sejam **compatíveis entre si**. O Abstract Factory agrupa essas criações numa única
fábrica e garante essa compatibilidade.

### Demonstração
`Main.demonstrarPagamentos(...)` cria os pedidos com os criadores do Factory Method (`CriadorPedidoApp` e `CriadorPedidoBalcao`) e paga três pedidos: um pelo PagFácil (aprovado), um pelo Banco do Vale
(aprovado) e um pedido de R$ 360,68 (R$ 343,50 + 5% de taxa de serviço), que o antifraude do Banco do Vale recusa (limite de R$ 300) e que
depois é aprovado pelo PagFácil. O `ServicoPagamento` é o mesmo nos dois casos; só muda a fábrica passada.
