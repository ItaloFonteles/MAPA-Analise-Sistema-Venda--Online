# PROJETO DE SISTEMA DE VENDAS ONLINE
## Análise e Modelagem de Classes

**Data**: 19 de abril de 2026  
**Responsável**: Time de Desenvolvimento  
**Escopo**: Modelagem do domínio para sistema de e-commerce varejista

---

## 1. ANÁLISE DO PROBLEMA

A empresa de varejo necessita de um sistema de vendas online que integre:

✓ Cadastro de clientes com autenticação  
✓ Catálogo de produtos com informações básicas  
✓ Gerenciamento de carrinho de compras  
✓ Processamento de pedidos com múltiplas opções de envio e pagamento  
✓ Suporte a orçamentos (pedidos não finalizados)  
✓ Cálculo dinâmico de custos de envio por quilo  

---

## 2. CONCEITOS-CHAVE IDENTIFICADOS

| Conceito | Tipo | Descrição |
|---|---|---|
| **Cliente** | Entidade | Usuário do sistema com dados cadastrais e acesso |
| **Produto** | Entidade | Item disponível para venda com peso variável |
| **Carrinho** | Agregador | Guarda temporariamente produtos selecionados |
| **ItemCarrinho** | Relação | Associação produto-quantidade |
| **Pedido** | Agregador | Representa compra ou orçamento com status |
| **FormaEnvio** | Catálogo | Define tipos de entrega e custos |
| **FormaPagamento** | Catálogo | Define métodos de pagamento aceitos |

---

## 3. ESTRUTURA DAS CLASSES

### 3.1 Hierarquia de Relacionamentos

```
Cliente (1)
├── CarrinhoCompras (1)
│   └── ItemCarrinho (*)
│       └── Produto (1)
└── Pedido (*)
    ├── ItemCarrinho (*)
    │   └── Produto (1)
    ├── FormaEnvio (1)
    └── FormaPagamento (1)
```

### 3.2 Atributos por Classe

**Cliente**
- nome, endereco, cpf, usuario, senha, email

**Produto**
- nome, peso

**CarrinhoCompras**
- dataCriacao, itens

**ItemCarrinho**
- produto, quantidade

**Pedido**
- numero, dataPedido, status, valorTotal, itens, formaEnvio, formaPagamento

**FormaEnvio**
- nome, valorPorQuilo

**FormaPagamento**
- nome, tipo

### 3.3 Responsabilidades por Classe

| Classe | Responsabilidades |
|---|---|
| **Cliente** | Gerenciar perfil, recuperar senha, acessar carrinho e pedidos |
| **Produto** | Fornecer informações de nome e peso |
| **CarrinhoCompras** | Adicionar/remover produtos, calcular peso total, gerenciar itens |
| **ItemCarrinho** | Armazenar produto e quantidade, calcular subtotais |
| **Pedido** | Gerenciar itens, finalizar como venda/orçamento, calcular totais |
| **FormaEnvio** | Calcular custos de envio baseado em peso |
| **FormaPagamento** | Validar e processar pagamentos |

---

## 4. FLUXOS PRINCIPAIS DE NEGÓCIO

### Fluxo 1: Criar Orçamento
1. Cliente cadastrado e autenticado
2. Produtos adicionados ao carrinho
3. Forma de envio selecionada
4. Forma de pagamento selecionada
5. Pedido criado com status "ORCAMENTO"
6. Sistema calcula total (produtos + envio)
7. Orçamento salvo no sistema (sem finalizar)

### Fluxo 2: Converter Orçamento em Pedido
1. Cliente revisa orçamento
2. Pode alterar forma de envio/pagamento
3. Finaliza como pedido
4. Status muda para "PEDIDO_FINALIZADO"
5. Pagamento é processado

### Fluxo 3: Compra Direta
1. Cliente adiciona produtos
2. Seleciona envio e pagamento
3. Finaliza imediatamente como pedido
4. Bypass do status orçamento

---

## 5. REGRAS DE NEGÓCIO

1. **Peso no Cálculo de Envio**: Valor final = Peso total × Valor por quilo da forma de envio
2. **Orçamento Flexível**: Não consome estoque, permite múltiplas revisões
3. **Carrinho Único**: Cada cliente possui exatamente um carrinho ativo
4. **Status Imutável**: Uma vez finalizado como pedido, o orçamento não pode ser alterado
5. **Validação de Pedido**: Não pode finalizar sem itens, envio e pagamento
6. **Itens Duplicáveis**: Mesmo produto pode aparecer em múltiplos pedidos/carrinhos

---

## 6. DECISÕES DE DESIGN

### 6.1 Por que ItemCarrinho é uma classe separada?
- Permite quantidade variável por contexto (carrinho vs pedido)
- Facilita operações de adição/remoção sem modificar Produto
- Suporta cálculos de subtotal independentes

### 6.2 Por que Carrinho e Pedido são classes separadas?
- Carrinho: Temporário, múltiplas revisões, sem histórico
- Pedido: Permanente, rastreável, com status de processamento
- Permite trabalhar com múltiplos carrinhos em cenários futuros

### 6.3 Por que Status é String e não Enum?
- Flexibilidade para adicionar novos status (CANCELADO, DEVOLVIDO)
- Facilita serialização para banco de dados
- Alternativa: Usar Enum para melhor type-safety

### 6.4 Cálculo de Envio Dinâmico
- Peso total é calculado no momento (produto.peso × item.quantidade)
- Permite mudanças de forma de envio sem recálculos manuais
- Integração com sistema de logística é simples

---

## 7. EXTENSÕES FUTURAS

1. **Sistema de Recomendação**: Adicionar classe `RecomendadorProdutos`
2. **Histórico de Alterações**: Rastrear mudanças em Pedido/Orçamento
3. **Cupons de Desconto**: Classe `Cupom` com regras de aplicação
4. **Avaliações de Produtos**: Classe `Avaliacao` associada a Produto
5. **Endereços Múltiplos**: Classe `Endereco` para Cliente (1:*)
6. **Inventário**: Classe `EstoqueItemProduto` para controle de quantidade
7. **Notificações**: Sistema de eventos para mudanças de pedido
8. **Devolução**: Classe `Devolucao` associada a Pedido

---

## 8. PADRÕES DE DESIGN UTILIZADOS

| Padrão | Onde | Razão |
|---|---|---|
| **Composition** | Cliente → CarrinhoCompras | Reutilização de comportamento |
| **Aggregation** | Pedido → ItemCarrinho | Agregação sem propriedade exclusiva |
| **Value Object** | ItemCarrinho | Objeto imutável com identidade combinada |
| **Repository Pattern** | (Futuro) | Para persistência de Pedidos |
| **Strategy Pattern** | (Futuro) FormaEnvio/FormaPagamento | Para diferentes implementações |

---

## 9. ARQUIVOS ENTREGUES

1. **MODELO_CLASSES.md** - Documentação detalhada do modelo
2. **ClassesVendas.java** - Implementação das 7 classes principais
3. **ExemploUsoSistema.java** - Demonstração de fluxos completos
4. **RESUMO_PROJETO.md** - Este arquivo

---

## 10. PRÓXIMOS PASSOS

- [ ] Implementar persistência em banco de dados
- [ ] Integrar com sistema de pagamento real
- [ ] Criar camada de API REST
- [ ] Implementar autenticação e autorização
- [ ] Desenvolver interface do usuário
- [ ] Adicionar testes unitários
- [ ] Documentar API com Swagger
- [ ] Configurar ambiente de deployment

---

## CONCLUSÃO

O modelo proposto atende completamente aos requisitos do cenário descrito, oferecendo:

✓ Separação clara de responsabilidades  
✓ Flexibilidade para orçamentos e pedidos  
✓ Cálculos dinâmicos de custos  
✓ Rastreabilidade de transações  
✓ Extensibilidade para novas funcionalidades  

O sistema está pronto para implementação completa e integração com módulos de interface, banco de dados e processamento de pagamentos.

---

**Data de Conclusão**: 19 de abril de 2026
