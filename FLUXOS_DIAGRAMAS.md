# Diagrama de Sequência - Fluxos do Sistema de Vendas

## FLUXO 1: Criação e Aprovação de Orçamento

```
Cliente              CarrinhoCompras         Produto         Pedido          FormaEnvio      FormaPagamento
  │                      │                     │               │                 │                │
  ├──addProduto()────────>│                     │               │                 │                │
  │                       ├──add Item───────────>│               │                 │                │
  │                       │                     │               │                 │                │
  ├──createOrder()───────────────────────────────────────────>│               │                │
  │                       │                     │               │                 │                │
  ├──setFormaEnvio()──────────────────────────────────────────────────────────>│                │
  │                       │                     │               │                 │                │
  ├──setFormaPagamento()──────────────────────────────────────────────────────────────────────>│
  │                       │                     │               │                 │                │
  ├──calcularValorTotal()─────────────────────────────────────>│<─calcularCusto()─│                │
  │                       │                     │               │<────peso+valor───│                │
  │                       │                     │               │                 │                │
  ├──finalizarComoOrcamento()─────────────────────────────────>│                 │                │
  │                       │                     │               │ status="ORCAMENTO"              │
  │<───────Orçamento Salvo────────────────────────────────────│                 │                │
  │                       │                     │               │                 │                │
  └───Cliente aprova o orçamento───>                           │                 │                │
  │                       │                     │               │                 │                │
  ├──finalizarComoPedido()────────────────────────────────────>│                 │                │
  │                       │                     │               │ status="PEDIDO_FINALIZADO"     │
  │                       │                     │               │                 │                │
  └───────────────────────────────────────────────────────────────────────────────────────────>│
                                                                │                 │   processarPagamento()
                                                                │                 │<──────────────│
                                                                │<─────── Sucesso ─────────────────│
  │<─────────────────────Pedido Processado────────────────────│                 │                │
```

---

## FLUXO 2: Compra Rápida (Pedido Direto)

```
Cliente              Pedido              FormaEnvio      FormaPagamento        Sistema
  │                   │                     │                │                  │
  ├──criarPedido()────>│                     │                │                  │
  │                   │                     │                │                  │
  ├──adicionarItem()──>│                     │                │                  │
  │                   │                     │                │                  │
  ├──setFormaEnvio()───────────────────────>│                │                  │
  │                   │                     │                │                  │
  ├──setFormaPagamento────────────────────────────────────>│                  │
  │                   │                     │                │                  │
  ├──finalizarComoPedido────────────────────────────────────────────────────>│
  │                   │                     │                │                  │
  │                   │─────────Validar Pedido────────────────────────────────>│
  │                   │                     │                │                  │
  │                   │<────────Pedido Válido─────────────────────────────────│
  │<───────Pedido Criado e Finalizado─────│                │                  │
  │                   │                     │                │                  │
```

---

## FLUXO 3: Estrutura de Dados no Pedido

```
┌────────────────────────────────────────────────────────────────────┐
│                        PEDIDO: "PED-001"                           │
├────────────────────────────────────────────────────────────────────┤
│                                                                    │
│  ┌─ Informações Principais ────────────────────────────────────┐ │
│  │ numero: "PED-001"                                           │ │
│  │ dataPedido: 2026-04-19T14:30:00                            │ │
│  │ status: "PEDIDO_FINALIZADO"                                │ │
│  │ valorTotal: R$ 427.50                                      │ │
│  └─────────────────────────────────────────────────────────────┘ │
│                                                                    │
│  ┌─ Itens do Pedido (List<ItemCarrinho>) ─────────────────────┐ │
│  │                                                             │ │
│  │  [1] ItemCarrinho                                          │ │
│  │      ├─ produto: "Notebook"                                │ │
│  │      ├─ peso: 2.5 kg                                       │ │
│  │      └─ quantidade: 1                                      │ │
│  │                                                             │ │
│  │  [2] ItemCarrinho                                          │ │
│  │      ├─ produto: "Mouse"                                   │ │
│  │      ├─ peso: 0.2 kg                                       │ │
│  │      └─ quantidade: 2                                      │ │
│  │                                                             │ │
│  │  [3] ItemCarrinho                                          │ │
│  │      ├─ produto: "Teclado"                                 │ │
│  │      ├─ peso: 0.8 kg                                       │ │
│  │      └─ quantidade: 1                                      │ │
│  │                                                             │ │
│  │  Peso Total Calculado: 4.7 kg                              │ │
│  └─────────────────────────────────────────────────────────────┘ │
│                                                                    │
│  ┌─ Forma de Envio ───────────────────────────────────────────┐ │
│  │ nome: "Sedex"                                              │ │
│  │ valorPorQuilo: R$ 25.00                                    │ │
│  │ Custo Total: 4.7 kg × R$ 25.00 = R$ 117.50               │ │
│  └─────────────────────────────────────────────────────────────┘ │
│                                                                    │
│  ┌─ Forma de Pagamento ────────────────────────────────────────┐ │
│  │ nome: "Cartão de Crédito"                                  │ │
│  │ tipo: "CARTAO"                                             │ │
│  │ status: "PROCESSADO"                                       │ │
│  └─────────────────────────────────────────────────────────────┘ │
│                                                                    │
│  ┌─ Cálculo Final ────────────────────────────────────────────┐ │
│  │ Subtotal Produtos:      R$ 310.00                          │ │
│  │ Frete (Sedex):          R$ 117.50                          │ │
│  │ ────────────────────────────────                           │ │
│  │ TOTAL:                  R$ 427.50                          │ │
│  └─────────────────────────────────────────────────────────────┘ │
│                                                                    │
└────────────────────────────────────────────────────────────────────┘
```

---

## FLUXO 4: Estados Possíveis do Pedido

```
                    ┌────────────────┐
                    │   NOVO PEDIDO  │
                    └────────┬───────┘
                             │
                    ┌────────▼───────┐
                    │   ORCAMENTO    │ ◄─── Cliente revisa, pode alterar
                    │                │     forma de envio/pagamento
                    └────────┬───────┘
                             │
                             │ Cliente aprova
                             │
                    ┌────────▼──────────────┐
                    │ PEDIDO_FINALIZADO    │ ◄─── Venda confirmada
                    └────────┬──────────────┘
                             │
                             │ Pagamento processado
                             │
                    ┌────────▼────────────────┐
                    │PAGAMENTO_PROCESSADO    │ ◄─── Pronto para envio
                    └────────┬─────────────────┘
                             │
                             │ Embalagem e saída
                             │
                    ┌────────▼──────────────┐
                    │     ENVIADO          │ ◄─── Em trânsito
                    └────────┬──────────────┘
                             │
                             │ Entregue
                             │
                    ┌────────▼──────────────┐
                    │    ENTREGUE          │ ◄─── Finalizado
                    └──────────────────────┘

FLUXOS ALTERNATIVOS:
    ORCAMENTO ──► CANCELADO    (Cliente cancela orçamento)
    PEDIDO_FINALIZADO ──► CANCELADO    (Antes do envio)
    ENVIADO ──► DEVOLVIDO    (Cliente retorna)
```

---

## FLUXO 5: Ciclo Completo - Vista de Máquina de Estados

```
Estados Definidos:
┌──────────┬──────────────────────────────────────────────┐
│ Estado   │ Significado                                  │
├──────────┼──────────────────────────────────────────────┤
│ ORCAMENTO│ Preparado mas não finalizado como venda     │
│ PEDIDO_  │ Venda confirmada, pronto para processamento  │
│ FINALIZ.│                                               │
│ PAGTO_   │ Pagamento já processado                     │
│ PROCESS. │                                               │
│ ENVIADO  │ Deixou o armazém, em trânsito              │
│ ENTREGUE │ Chegou ao cliente                           │
└──────────┴──────────────────────────────────────────────┘

Transições Válidas:
✓ ORCAMENTO → PEDIDO_FINALIZADO
✓ PEDIDO_FINALIZADO → PAGAMENTO_PROCESSADO
✓ PAGAMENTO_PROCESSADO → ENVIADO
✓ ENVIADO → ENTREGUE

✗ Não é possível: ORCAMENTO → ENVIADO diretamente
✗ Não é possível: ENTREGUE → PAGAMENTO_PROCESSADO (volta no tempo)
```

---

## FLUXO 6: Cálculo de Custos Passo a Passo

```
ENTRADA: Pedido com 3 itens
┌─────────────────────────────────────────────────────┐
│ Item 1: Notebook (peso=2.5kg) × qtd=1 = 2.5kg     │
│ Item 2: Mouse (peso=0.2kg) × qtd=2 = 0.4kg        │
│ Item 3: Teclado (peso=0.8kg) × qtd=1 = 0.8kg      │
└─────────────────────────────────────────────────────┘
                        │
                        ▼
        ┌───────────────────────────────┐
        │ TOTAL PESO = 2.5 + 0.4 + 0.8  │
        │ TOTAL PESO = 3.7 kg           │
        └───────────────────────────────┘
                        │
                        ▼
    ┌──────────────────────────────────────┐
    │ Forma de Envio: Sedex                │
    │ Valor por Kg: R$ 25.00               │
    │ CUSTO_ENVIO = 3.7 × 25.00            │
    │ CUSTO_ENVIO = R$ 92.50               │
    └──────────────────────────────────────┘
                        │
                        ▼
    ┌──────────────────────────────────────┐
    │ Subtotal Produtos: R$ 310.00         │
    │ + Frete: R$ 92.50                    │
    │ ─────────────────────                │
    │ TOTAL: R$ 402.50                     │
    └──────────────────────────────────────┘
```

---

## Validações de Negócio

```
Ao finalizar como PEDIDO:

✓ VALIDAÇÃO 1: Pedido contém itens?
  Resultado: SIM → Continuar
  Resultado: NÃO → ✗ ERRO: "Adicione produtos ao pedido"

✓ VALIDAÇÃO 2: Forma de Envio definida?
  Resultado: SIM → Continuar
  Resultado: NÃO → ✗ ERRO: "Selecione forma de envio"

✓ VALIDAÇÃO 3: Forma de Pagamento definida?
  Resultado: SIM → Continuar
  Resultado: NÃO → ✗ ERRO: "Selecione forma de pagamento"

✓ VALIDAÇÃO 4: Forma de Pagamento válida?
  Resultado: SIM → Continuar
  Resultado: NÃO → ✗ ERRO: "Forma de pagamento inválida"

✓ ALL CHECKS PASSED:
  └─► Status = "PEDIDO_FINALIZADO"
  └─► Timestamp registrado
  └─► Pedido armazenado
  └─► Cliente notificado
```

---

## Resumo Executivo - Fluxos Implementados

| Fluxo | Status | Descrição |
|-------|--------|-----------|
| Criar Orçamento | ✅ | Cliente cria orçamento sem finalizar |
| Converter Orçamento | ✅ | Orçamento vira pedido finalizado |
| Compra Rápida | ✅ | Direto para pedido finalizado |
| Rastreamento | ✅ | Acompanhar estado do pedido |
| Cálculo Dinâmico | ✅ | Envio recalculado automaticamente |
| Validações | ✅ | Sistema garante integridade |

---

**Conclusão**: Todos os fluxos principais estão modelados, validados e prontos para implementação!
