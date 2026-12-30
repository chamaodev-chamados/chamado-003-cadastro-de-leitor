# Chamado 003: Cadastro de leitor aceita e-mail e CPF inválidos

| | |
|---|---|
| **ID** | 003 |
| **Tipo** | Feature |
| **Nível** | Fácil |
| **Prioridade** | Média |
| **Aberto por** | Beatriz Amaral, coordenadora da biblioteca |

## Contexto

Oi! Aqui é a Beatriz, da Páginas & Café. O cadastro de leitores aceita qualquer coisa. Na semana passada fui avisar um leitor que o livro reservado tinha chegado e o e-mail dele era `joao arroba exemplo`. Também achamos CPF faltando número, CPF inventado e a mesma pessoa cadastrada duas vezes.

Quem atende no balcão precisa saber, na hora, **o que** está errado, para corrigir com o leitor ainda ali na frente.

## Descrição

O cadastro de leitor (`POST /readers`) precisa conferir os dados antes de gravar. Quando houver dado inválido, nada é gravado e a resposta diz quais campos estão errados.

Exemplo de cadastro que hoje é aceito e não deveria ser:

```json
{ "name": "", "email": "joao arroba exemplo", "cpf": "123" }
```

Resposta esperada para ele (**400**):

```json
{
  "status": 400,
  "message": "Dados inválidos.",
  "errors": [
    { "field": "name", "message": "..." },
    { "field": "email", "message": "..." },
    { "field": "cpf", "message": "..." }
  ]
}
```

O texto de cada `message` dentro de `errors` é livre, desde que esteja em português e ajude o atendente. A ordem dos itens não importa.

## Critérios de aceite

- **CA-01:** `name`, `email` e `cpf` são obrigatórios. Campo ausente, nulo, vazio ou só com espaços é inválido.
- **CA-02:** o e-mail precisa ter um nome, um único `@` e um domínio com ponto, sem espaços. O domínio não pode ter partes vazias entre os pontos (como em `leitor@example..com`). `leitor@example.com` é aceito; `leitor`, `leitor@`, `@example.com` e `leitor@example` são recusados.
- **CA-03:** o CPF é aceito em dois formatos: `00000000000` ou `000.000.000-00`. Qualquer outro formato é recusado.
- **CA-04:** o CPF precisa ter os dígitos verificadores corretos. Sequências com os onze dígitos iguais (como `111.111.111-11`) são recusadas.
- **CA-05:** o CPF é gravado e devolvido pela API só com os 11 dígitos. O mesmo CPF já cadastrado é recusado como repetido (**409**), em qualquer um dos dois formatos.
- **CA-06:** dados inválidos recebem **400** no formato acima, com **todos** os campos inválidos na mesma resposta, cada campo uma única vez.
- **CA-07:** as respostas **404** e **409** continuam exatamente como são hoje, apenas com `status` e `message`.
- **CA-08:** a nova funcionalidade possui testes automatizados, cobrindo cadastros aceitos e recusados.
- **CA-09:** todos os testes existentes continuam passando.

Para testar à mão, use só dados fictícios. O CPF `529.982.247-25` passa na conferência dos dígitos e não está cadastrado nos dados de exemplo.

## Fora de escopo

- Não mude as regras de empréstimo e devolução.
- Não confirme o e-mail por envio de mensagem nem consulte o CPF em serviço externo.
- Não crie endpoints novos nem troque o banco de dados.
- Não imponha limite de tamanho ao nome.
- Não mude a unicidade do e-mail para ignorar maiúsculas e minúsculas.
- O formato da resposta para JSON malformado ou corpo ausente não é avaliado.

## Restrições

- Não apague nem enfraqueça testes para fazê-los passar.
- Você pode adicionar dependências gerenciadas pelo Spring Boot, sem trocar as versões das que já existem.
- Prazo fictício: a Beatriz quer isso antes do mutirão de cadastro do próximo sábado.

<details>
<summary>Precisa de uma pista?</summary>

Acompanhe um cadastro desde a chegada da requisição até o banco e pergunte-se em que ponto cada conferência faz mais sentido. Depois, veja como os erros que já existem viram resposta. Teste também o mesmo CPF escrito de duas maneiras.

</details>
