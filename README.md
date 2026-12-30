# Páginas & Café: biblioteca

A **Páginas & Café** é uma cafeteria de bairro com uma biblioteca comunitária. Este sistema cadastra os leitores e controla os empréstimos de livros.

> Este repositório é um **chamado** do [Chama o Dev](https://github.com/obrenoxs/chama-o-dev): um problema de uma empresa fictícia para você resolver como em um trabalho real.

## Como rodar

Você precisa do **JDK 25** instalado.

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080` com um banco H2 em memória, já populado com leitores e empréstimos de exemplo.

## Como testar

```bash
./mvnw test
```

## Como começar o chamado

Leia **[`docs/TICKET.md`](docs/TICKET.md)**.

Para se situar no código, os documentos de apoio são:
[`docs/EMPRESA.md`](docs/EMPRESA.md), [`docs/ARQUITETURA.md`](docs/ARQUITETURA.md) e [`docs/CONVENCOES.md`](docs/CONVENCOES.md).

## Como entregar

1. Clique em **Use this template** e crie um repositório **seu** a partir deste.
2. Resolva o chamado e faça `push` no branch principal.
3. Confira se o workflow **CI** ficou verde na aba *Actions* do seu repositório.
4. Informe o link do seu repositório na plataforma Chama o Dev.
