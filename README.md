## Automação de Testes de API REST com Java & REST Assured

Suíte de testes automatizados desenvolvida em Java para validação funcional, de status HTTP e de contratos JSON em APIs RESTful públicas, utilizando REST Assured, JUnit 5 e Hamcrest.

## Objetivo do Projeto

Demonstrar a aplicação de boas práticas na automação de testes na camada de integração/API, cobrindo:

Validação de códigos de status HTTP (200 OK, etc.).

Verificação de campos simples, tipos de dados e substrings no corpo da resposta.

Inspeção de estruturas JSON complexas, incluindo objetos aninhados (nested objects) e arrays/listas.

Aplicação do padrão Given-When-Then (BDD) para legibilidade dos cenários de teste.

## Tecnologias Utilizadas

Linguagem: Java 17+

Gerenciador de Dependências & Build: Maven

Framework de Testes: JUnit 5 (Jupiter)

Biblioteca de Testes de API: REST Assured

Biblioteca de Asserções: Hamcrest Matchers

## Cenários de Teste Cobertos

| Classe de Teste | API Alvo | Cenários Validados |
| :--- | :--- | :--- |
| `PostsApiTest` | JSONPlaceholder | Consulta de post específico (`GET /posts/1`), validação de status `200` e correspondência exata de `id`. |
| `ViaCepApiTest` | ViaCEP | Consulta de CEP válido (`GET /ws/01001000/json/`) e validação da Unidade Federativa (`uf`). |
| `UsersApiTest` | JSONPlaceholder | Consulta de usuário (`GET /users/1`) e validação de atributos de perfil (`name`, `email` e `address`). |
| `ProductsJsonValidationTest` | DummyJSON | Consulta de produto (`GET /products/1`), validação de preço (`greaterThan`), tamanho e chaves de objeto aninhado (`dimensions`) e itens de lista (`tags`). |
| `SuitTestesContrato` | PokéAPI | Validação completa de recurso (`GET /api/v2/pokemon/pikachu` — status `200`, campos simples, `base_experience > 100`, objeto aninhado `species.name`, listas `abilities` e `types`), verificação de coleção raiz (`GET /api/v2/type` — itens e tamanho `20`) e cenário negativo (`GET /api/v2/pokemon/kurama` — status `404` e mensagem `"Not Found"`). |

## Desenvolvido por Jzilse