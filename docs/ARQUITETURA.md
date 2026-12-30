# Arquitetura

Aplicação Spring Boot em camadas, com banco H2 em memória.

## Pacotes

Tudo está em `com.paginasecafe.biblioteca`:

| Pacote | Responsabilidade |
|---|---|
| `controller` | Recebe as requisições HTTP e devolve as respostas. Não tem regra de negócio |
| `service` | Regras de negócio e coordenação das operações |
| `repository` | Acesso ao banco (interfaces Spring Data JPA) |
| `entity` | Entidades JPA: `Reader` e `Loan` |
| `dto` | Objetos de entrada e saída da API (`...Request` e `...Response`) |
| `exception` | Exceções de negócio e o tratamento global de erros |
| `config` | Configuração, como o relógio (`Clock`) usado nas datas |

## Modelo de dados

```
Reader (1) ────< Loan (N)
  id               id
  name             reader_id
  email (único)    bookTitle
  cpf (único)      borrowedOn
                   returnedOn
```

## Fluxo principal de uma requisição

```
HTTP -> Controller -> Service -> Repository -> H2
                         |
                         +-> exceções de negócio -> GlobalExceptionHandler -> JSON de erro
```

## Endpoints

| Método | Rota | O que faz |
|---|---|---|
| POST | `/readers` | Cadastra um leitor (`name`, `email`, `cpf`) |
| GET | `/readers` | Lista os leitores |
| GET | `/readers/{id}` | Detalha um leitor |
| POST | `/readers/{readerId}/loans` | Empresta um livro (`bookTitle`) |
| GET | `/readers/{readerId}/loans` | Lista os empréstimos do leitor |
| POST | `/loans/{id}/return` | Registra a devolução |

## Dados iniciais

O arquivo `src/main/resources/data.sql` cadastra 2 leitores e 2 empréstimos, todos fictícios. Os testes de serviço usam objetos próprios; os testes de API sobem a aplicação com esses dados.
