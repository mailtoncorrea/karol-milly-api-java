# Karol Milly API ☕

API REST desenvolvida em Java com Spring Boot para o gerenciamento comercial da loja **Karol Milly**, contemplando o controle de clientes, produtos, estoque, vendas e relatórios.

## 🎯 Objetivo do Projeto

Este projeto foi criado para colocar em prática os conhecimentos adquiridos durante a minha **Formação Java da Alura**, aplicando conceitos de desenvolvimento back-end, arquitetura em camadas, persistência de dados e boas práticas com Git e GitHub.

A aplicação representa a **migração e evolução para o ecossistema Java/Spring** de um sistema de gestão comercial que já desenvolvi anteriormente em **Python** e que segue em evolução contínua.

## 🛠️ Tecnologias Utilizadas

* **Java** (JDK 21+)
* **Spring Boot** (Spring Web, Spring Data JPA)
* **PostgreSQL** (Banco de Dados Relacional)
* **Maven** (Gerenciamento de dependências)
* **Git & GitHub** (Versionamento com fluxo de branches e Pull Requests)

## 📌 Módulos Planejados

- [ ] **Gestão de Clientes e Saldo Devedor** (`feat/clientes`) — *Em desenvolvimento*
- [ ] **Catálogo de Produtos e Controle de Estoque** (`feat/produtos-estoque`)
- [ ] **Registro de Vendas e Pagamentos** (`feat/vendas-pagamentos`)
- [ ] **Autenticação e Segurança** (`feat/auth`)
- [ ] **Geração de Relatórios em PDF** (`feat/relatorios-pdf`)

## 🚀 Como Executar o Projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/mailtoncorrea/karol-milly-api-java
   ```
2. Acesse a pasta do projeto:
   ```bash
   cd karol-milly-api-java
   ```
3. Configure as credenciais do **PostgreSQL** no arquivo `src/main/resources/application.properties`.
4. Execute a aplicação via Maven:
   ```bash
   ./mvnw spring-boot:run
   ```

## 👨‍💻 Autor
Projeto em andamento
Desenvolvido por **Mailton Correa** — [GitHub](https://github.com/mailtoncorrea)
