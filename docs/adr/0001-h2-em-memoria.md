# ADR 0001: Banco H2 em memória

**Status:** aceito

## Contexto

O sistema precisa subir e ser testado em qualquer máquina sem instalar nem configurar um banco de dados.

## Decisão

Usar o H2 em memória, com o esquema gerado pelo JPA e os dados iniciais em `data.sql`.

## Consequências

- Clonar e rodar `./mvnw test` funciona sem nenhuma configuração.
- Os dados somem quando a aplicação para.
- Em produção, a biblioteca usaria um banco persistente, e a troca fica concentrada na configuração em `application.properties`.
