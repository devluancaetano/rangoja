# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina 55PPR — Padrões de Projeto (UDESC CEAVI), Prof. Ivens Diego Müller.

## Integrantes
- Luan Caetano
- Muhammad Adeel Bhatti
- Guilherme Wolff
- Lucas Jacinto

## Como compilar e executar
Requer **Java 17 ou superior**. Java puro, sem frameworks nem bibliotecas externas.

**Pela IDE:** abra a pasta do projeto no IntelliJ ou no VS Code e rode a classe
`br.udesc.ceavi.ppr.projeto.Main`.

**Pelo terminal** (na raiz do projeto):
```bash
# Linux / macOS
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.udesc.ceavi.ppr.projeto.Main
```
```powershell
# Windows (PowerShell)
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out br.udesc.ceavi.ppr.projeto.Main
```

## Funcionalidades (Entrega 1 — v1.0)
| Requisito | O que faz | Padrão |
|---|---|---|
| RF01 | Cadastro de restaurantes e itens de cardápio (nome, descrição, preço, categoria, tempo de preparo) | — |
| RF02 | Criação de pedidos com um ou mais itens e cálculo do subtotal | — |
| RF03 | Configuração global da plataforma (taxa de serviço, raio máximo de entrega), alterável em execução, e geração de IDs únicos `PED-000001`, `PED-000002`... | Singleton |
| RF04 | Criação de pedidos por canal de venda: aplicativo (taxa de serviço), balcão (sem entrega, sem taxa) e telefone (taxa de serviço + taxa de atendimento) | Factory Method |
| RF05 | Pagamento por provedores (PagFácil e Banco do Vale), cada um com processador, comprovante e antifraude compatíveis entre si | Abstract Factory |

O `Main` executa um roteiro de demonstração que passa por todos os requisitos e padrões acima.

## Documentação
- `docs/padroes.md`: para cada padrão, o problema, as classes participantes, o diagrama e a alternativa descartada.
- `docs/diagrama-geral.md`: diagrama de classes geral do sistema.

## Valores monetários
Todos os valores usam `BigDecimal`, para evitar erros de arredondamento de `double`.

## Uso de IA
Utilizamos o Claude (Anthropic) como apoio para tirar dúvidas, estruturar o projeto e revisar código. Todo o código foi revisado e compreendido pelos integrantes.
