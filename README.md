# Meetup Manager — Testes com TDD em Java + Spring Boot [guiado pela Rocketseat!](https://app.rocketseat.com.br/classroom/creators/lesson/entendendo-tdd-na-pratica-em-um-projeto-com-java)

Projeto desenvolvido para consolidar conhecimentos em **Test-Driven Development (TDD)** utilizando o ecossistema **Spring Boot**.  
O foco é demonstrar como o TDD melhora o **design do código**, **a confiabilidade das funcionalidades** e **a manutenção a longo prazo** em aplicações Java.

---

## 🚀 Objetivos do projeto

- Aplicar o ciclo **Red → Green → Refactor** do TDD.  
- Escrever testes para **Repository**, **Service** e **Controller**, cobrindo da lógica de negócio até as requisições HTTP.  
- Praticar boas práticas com **JUnit 5**, **Mockito**, **AssertJ** e **MockMvc**.  
- Aprender a estruturar testes limpos e previsíveis seguindo o padrão **AAA (Arrange, Act, Assert)**.

---

## 🧩 Tecnologias e ferramentas

- **Java 17+**
- **Spring Boot**
- **JUnit 5**
- **Mockito / BDDMockito**
- **Spring Test (MockMvc, TestEntityManager)**
- **AssertJ**
- **Maven**

---

## 🧠 Conceitos aplicados

- **TDD (Test-Driven Development):** desenvolvimento orientado a testes para garantir qualidade e segurança.  
- **Mocking:** simulação de dependências externas (ex: `RegistrationRepository`) para testar a lógica de forma isolada.  
- **Camadas testáveis:** cada camada é validada separadamente:
  - `RepositoryTest` → persistência e integridade dos dados.  
  - `ServiceTest` → regras de negócio e validações.  
  - `ControllerTest` → rotas, payloads e status HTTP.  
- **Boas práticas:** nomes descritivos, métodos auxiliares reutilizáveis e testes independentes.

## ✅ Principais aprendizados

- Escrever testes **antes do código** ajuda a pensar primeiro no comportamento desejado.  
- O TDD reduz bugs, melhora o design e facilita a refatoração.  
- **Mocks e asserts bem definidos** tornam o código mais limpo e previsível.  
- Automatizar testes permite **entregar com confiança**, mesmo em projetos grandes.
