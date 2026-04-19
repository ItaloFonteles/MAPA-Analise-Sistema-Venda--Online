# Modelo de Classes - Sistema de Vendas Online

## Visão Geral
Este documento descreve o modelo de classes para o sistema de vendas online de uma empresa de varejo.

---

## Classes e Especificações

### 1. **Cliente**
**Responsabilidade**: Representar um usuário do sistema e armazenar dados cadastrais.

**Atributos**:
- `nome: String` - Nome completo do cliente
- `endereco: String` - Endereço de entrega
- `cpf: String` - CPF do cliente (identificação única)
- `usuario: String` - Usuário para login no sistema
- `senha: String` - Senha criptografada para acesso
- `email: String` - E-mail para recuperação de senha

**Métodos**:
- `alterarPerfil()` - Atualizar informações do cliente
- `recuperarSenha()` - Recuperar acesso à conta via e-mail

**Relacionamentos**:
- Possui 1 CarrinhoCompras
- Realiza vários Pedidos

---

### 2. **Produto**
**Responsabilidade**: Representar os itens disponíveis para venda no sistema.

**Atributos**:
- `nome: String` - Nome/descrição do produto
- `peso: Double` - Peso do produto em quilogramas

**Métodos**:
- `obterInformacoes()` - Retornar detalhes do produto

**Relacionamentos**:
- Pode ser referenciado em vários ItemCarrinho

---

### 3. **CarrinhoCompras**
**Responsabilidade**: Armazenar produtos temporariamente antes de finalizar a compra.

**Atributos**:
- `dataCriacao: LocalDateTime` - Data e hora de criação do carrinho
- `itens: List<ItemCarrinho>` - Lista de itens no carrinho

**Métodos**:
- `adicionarProduto(Produto, quantidade: int)` - Adicionar produto ao carrinho
- `removerProduto(Produto)` - Remover produto do carrinho
- `obterTotalPeso()` - Calcular peso total dos itens
- `obterItens()` - Retornar lista de itens
- `limpar()` - Esvaziar o carrinho

**Relacionamentos**:
- Pertence a 1 Cliente
- Contém vários ItemCarrinho

---

### 4. **ItemCarrinho**
**Responsabilidade**: Representar a relação entre um produto e a quantidade desejada.

**Atributos**:
- `quantidade: int` - Quantidade do produto no carrinho/pedido
- `produto: Produto` - Referência ao produto

**Métodos**:
- `obterSubtotal(valorUnitario: Double)` - Calcular valor total do item (quantidade × preço)

**Relacionamentos**:
- Referencia 1 Produto
- Pertence a 1 CarrinhoCompras ou 1 Pedido

---

### 5. **Pedido**
**Responsabilidade**: Representar uma compra realizada ou um orçamento.

**Atributos**:
- `numero: String` - Número único do pedido
- `dataPedido: LocalDateTime` - Data e hora do pedido
- `status: String` - Status (ORCAMENTO, PEDIDO_FINALIZADO, PAGAMENTO_PROCESSADO, ENVIADO, etc.)
- `valorTotal: Double` - Valor total do pedido (produtos + envio)
- `itens: List<ItemCarrinho>` - Lista de itens do pedido
- `formaEnvio: FormaEnvio` - Tipo de envio selecionado
- `formaPagamento: FormaPagamento` - Forma de pagamento utilizada

**Métodos**:
- `finalizarComoPedido()` - Converter para pedido finalizado (venda efetivada)
- `finalizarComoOrcamento()` - Salvar como orçamento (sem finalizar)
- `obterStatus()` - Retornar status atual
- `calcularValorEnvio()` - Calcular custo de envio baseado no peso
- `obterItens()` - Retornar itens do pedido
- `calcularValorTotal()` - Somar produtos + envio

**Relacionamentos**:
- Pertence a 1 Cliente
- Utiliza 1 FormaEnvio
- Utiliza 1 FormaPagamento
- Contém vários ItemCarrinho

---

### 6. **FormaEnvio**
**Responsabilidade**: Representar as opções de envio disponíveis.

**Atributos**:
- `nome: String` - Nome da forma de envio (Ex: "Sedex", "PAC", "Retirada na Loja")
- `valorPorQuilo: Double` - Valor cobrado por quilograma de peso

**Métodos**:
- `calcularCusto(pesoTotal: Double)` - Calcular custo total do envio (peso × valor/quilo)

**Relacionamentos**:
- Pode ser utilizada em vários Pedidos

---

### 7. **FormaPagamento**
**Responsabilidade**: Representar os métodos de pagamento aceitos.

**Atributos**:
- `nome: String` - Nome da forma de pagamento (Ex: "Cartão de Crédito", "PIX", "Boleto")
- `tipo: String` - Tipo de pagamento (CARTAO, TRANSFER, BOLETO, DINHEIRO, etc.)

**Métodos**:
- `processarPagamento()` - Executar a transação de pagamento
- `validar()` - Validar se a forma de pagamento é aceita

**Relacionamentos**:
- Pode ser utilizada em vários Pedidos

---

## Relacionamentos Principais

| Relacionamento | Tipo | Descrição |
|---|---|---|
| Cliente → CarrinhoCompras | 1:1 | Cada cliente possui um carrinho |
| Cliente → Pedido | 1:* | Um cliente pode fazer múltiplos pedidos |
| CarrinhoCompras → ItemCarrinho | 1:* | Um carrinho contém múltiplos itens |
| ItemCarrinho → Produto | *:1 | Vários itens podem referenciar o mesmo produto |
| Pedido → ItemCarrinho | 1:* | Um pedido contém múltiplos itens |
| Pedido → FormaEnvio | *:1 | Múltiplos pedidos podem usar a mesma forma de envio |
| Pedido → FormaPagamento | *:1 | Múltiplos pedidos podem usar a mesma forma de pagamento |

---

## Fluxo de Operação

1. **Cliente se cadastra** no sistema com nome, CPF, endereço, usuário, senha e e-mail
2. **Cliente busca e seleciona produtos** adicionando-os ao CarrinhoCompras
3. **Cliente visualiza carrinho** com todos os itens e quantidades
4. **Cliente escolhe FormaEnvio** (cálculo automático de custo baseado em peso)
5. **Cliente escolhe FormaPagamento**
6. **Opção 1 - Finalizar como Orçamento**: Salva tudo mas não efetiva a compra
7. **Opção 2 - Finalizar como Pedido**: Cria o Pedido com status de venda efetivada
8. **Sistema processa pagamento** e prepara envio
9. **Pedido pode ser consultado** pelo cliente para acompanhamento

---

## Notas Importantes

- O modelo separa a responsabilidade de carrinho (temporário) de pedido (permanente)
- Status flexível no Pedido permite diferentes estados (orçamento, finalizado, pagamento processado, enviado)
- A quantidade está em ItemCarrinho, não em Produto, permitindo quantidades variáveis por contexto
- FormaEnvio utiliza valor por quilo, o que requer cálculo dinâmico de peso total
- O sistema permite orçamentos sem comprometer o inventário até a finalização
