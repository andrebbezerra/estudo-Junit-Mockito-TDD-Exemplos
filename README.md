# 🧪 Estudo Prático: JUnit 5, Mockito e TDD em Java

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-8BC34A?style=for-the-badge)
![TDD](https://img.shields.io/badge/TDD-Test_Driven_Development-blue?style=for-the-badge)

Bem-vindo ao repositório **estudo-Junit-Mockito-TDD-Exemplos**! 🚀

Este projeto foi desenvolvido como parte de um estudo aprofundado sobre **Testes Unitários em Java**. O objetivo principal é demonstrar a evolução das técnicas de teste, partindo de cenários básicos sem dependências até casos complexos envolvendo simulações avançadas com Mockito e a aplicação prática do Test-Driven Development (TDD).

---

## 🎯 O Que Você Encontrará Aqui

O repositório está estruturado em **5 exemplos progressivos**, cada um abordando um conceito específico e importante no mundo dos testes de software.

### 1️⃣ O Básico: Lógica Simples Sem Dependências
**Classe:** `ValidadorSenha` | **Teste:** `ValidadorSenhaTest`
*   **Conceito:** Testes unitários puros, isolados de qualquer framework externo.
*   **O que foi aplicado:** Padrão **AAA** (Arrange, Act, Assert), `@BeforeEach`, `assertTrue` e `assertFalse`.
*   **Cenário:** Validação de regras de segurança para senhas de usuários.

### 2️⃣ Tratamento de Exceções e Testes Parametrizados
**Classe:** `ContaBancaria` | **Teste:** `ContaBancariaTest`
*   **Conceito:** Validação de regras de negócio que geram erros e redução de código repetitivo.
*   **O que foi aplicado:** `assertThrows` para capturar exceções, `@ParameterizedTest` e `@ValueSource` para testar múltiplos cenários de falha com uma única função.
*   **Cenário:** Operações de saque e depósito, impedindo valores negativos ou saques acima do saldo.

### 3️⃣ Introdução ao Mockito: Isolando Dependências
**Classe:** `GeradorRelatorioVendas` | **Teste:** `GeradorRelatorioVendasTest`
*   **Conceito:** Criação de *Test Doubles* (Dublês de Teste) para isolar a classe de produção de bancos de dados ou APIs externas.
*   **O que foi aplicado:** `@Mock`, `@InjectMocks`, `when().thenReturn()` e `verify()`.
*   **Cenário:** Geração de um relatório formatado a partir de dados simulados de um repositório de vendas.

### 4️⃣ Mockito Avançado: Capturando Argumentos
**Classe:** `CadastroUsuarioService` | **Teste:** `CadastroUsuarioServiceTest`
*   **Conceito:** Inspecionar o estado interno de objetos que são criados dentro do método testado e passados para outras dependências.
*   **O que foi aplicado:** `@Captor` e `ArgumentCaptor`.
*   **Cenário:** Validação se a senha padrão de um novo usuário foi corretamente criptografada antes de ser enviada ao repositório para salvamento.

### 5️⃣ Test-Driven Development (TDD)
**Classe:** `CalculadoraDesconto` | **Teste:** `CalculadoraDescontoTDDTest`
*   **Conceito:** O ciclo **Red-Green-Refactor**, onde o teste guia o design da classe.
*   **O que foi aplicado:** Criação do teste antes do código de produção, evolução incremental e refatoração segura usando `@CsvSource`.
*   **Cenário:** Implementação de uma calculadora de descontos progressivos para um e-commerce.

---

## 🛠️ Tecnologias Utilizadas

*   **Java** (Linguagem principal)
*   **JUnit 5 (Jupiter)** (Framework de testes)
*   **Mockito** (Framework para criação de *Mocks* e *Spies*)
*   **Maven** (Gerenciador de dependências)

---

## 🚀 Como Executar os Testes

1.  Clone este repositório:
    ```bash
    git clone https://github.com/andrebbezerra/estudo-Junit-Mockito-TDD-Exemplos.git
    ```
2.  Navegue até a pasta do projeto:
    ```bash
    cd estudo-Junit-Mockito-TDD-Exemplos
    ```
3.  Execute os testes via Maven:
    ```bash
    mvn test
    ```
    *Ou abra o projeto na sua IDE favorita (IntelliJ IDEA, Eclipse, VS Code) e rode os testes diretamente pela interface gráfica.*

---

## 📚 Referências de Estudo

Este repositório foi construído com base nas melhores práticas do mercado e literatura especializada, incluindo:
*   [1] Livro: *Desenvolvimento Real de Software*
*   [2] Padrão AAA (Arrange, Act, Assert)
*   [3] Documentação Oficial do JUnit 5
*   [4] Documentação Oficial do Mockito

---

*Desenvolvido por André Bezerra durante a jornada de aprimoramento em Engenharia de Software e Qualidade de Código.* 🚀
