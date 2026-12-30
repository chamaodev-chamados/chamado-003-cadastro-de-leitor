# ADR 0002: O CPF identifica o leitor

**Status:** aceito

## Contexto

Há muitos leitores com nomes parecidos, e a mesma pessoa não deve ter duas fichas, para que o limite de empréstimos valha.

## Decisão

Cada leitor tem um CPF e um e-mail únicos. O serviço recusa repetições e o banco reforça a regra com restrições de unicidade.

## Consequências

- Um segundo cadastro da mesma pessoa é recusado.
- Quem não tem CPF não consegue se cadastrar. A coordenação aceitou essa limitação.
