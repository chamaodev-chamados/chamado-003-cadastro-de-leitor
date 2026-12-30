# Convenções

## Código

- Código e nomes de classes, métodos e variáveis em **inglês**. Documentação em português.
- Pacotes por camada (`controller`, `service`, `repository`, `entity`, `dto`, `exception`).
- DTOs terminam em `Request` ou `Response` e são `record`.
- Injeção de dependências pelo **construtor**, sem `@Autowired` em campos de classes de produção.
- Controllers não contêm regra de negócio.

## Erros

Regras de negócio violadas lançam `BusinessRuleException` (resposta **409**). Recursos inexistentes lançam `ResourceNotFoundException` (resposta **404**). Toda resposta de erro é um JSON com `status` e `message`:

```json
{ "status": 404, "message": "Leitor não encontrado." }
```

Dados de entrada inválidos recebem **400** (e não 409). Só nesse caso a resposta traz também o campo `errors`, com um item por campo inválido:

```json
{ "status": 400, "message": "Dados inválidos.", "errors": [{ "field": "email", "message": "E-mail inválido." }] }
```

## Testes

- JUnit 5 e AssertJ.
- Nome no formato `metodo_shouldComportamento`, por exemplo `register_shouldSaveNewReader`.
- Cada teste não depende da ordem de execução.
- Dados de pessoas em testes e exemplos são sempre fictícios (e-mails em `@example.com`).

## Commits

Estilo Conventional Commits, em inglês: `fix: ...`, `feat: ...`, `test: ...`, `docs: ...`.
