## Diagrama MER (Modelo Entidade-Relacionamento)

```
Entidade: Imovel
- id (PK)
- endereco
- tipo
- quartos
- banheiros
- area
- valorAluguelSugerido
- disponivel

Entidade: Cliente
- id (PK)
- nome
- cpf
- telefone
- email

Entidade: Contrato
- id (PK)
- idImovel (FK -> Imovel.id)
- idCliente (FK -> Cliente.id)
- dataInicio
- dataFim
- valorAluguel
- ativo

Relacionamentos:
- Imovel 1 -- N Contrato (Um imóvel pode ter vários contratos, mas um contrato pertence a apenas um imóvel)
- Cliente 1 -- N Contrato (Um cliente pode ter vários contratos, mas um contrato pertence a apenas um cliente)
```

