# 🚀 GUIA RÁPIDO - COMECE AQUI!

Bem-vindo! Este guia vai te ajudar a começar com o projeto de vendas online.

---

## ⏱️ Começo Rápido (5 minutos)

### Passo 1: Entender a Visão Geral
**Arquivo**: `SUMARIO_ENTREGA.md`
- Leia as primeiras 3 seções
- Veja o diagrama de relacionamentos
- Entenda os 3 fluxos principais

### Passo 2: Ver na Prática
**Arquivo**: `ExemploUsoSistema.java`
- Compile: `javac ClassesVendas.java ExemploUsoSistema.java`
- Execute: `java ExemploUsoSistema`
- Veja o sistema funcionando ao vivo!

### Passo 3: Explorar as Classes
**Arquivo**: `ClassesVendas.java`
- Leia a classe `Cliente` (prime ira)
- Leia a classe `Pedido` (mais importante)
- Veja como tudo se conecta

---

## 📚 Estudo Aprofundado (30 minutos)

### Nível 1: Iniciante
1. `SUMARIO_ENTREGA.md` - Visão completa
2. `FLUXOS_DIAGRAMAS.md` - Ver os diagramas
3. Execute `ExemploUsoSistema.java`
4. Leia `MODELO_CLASSES.md` - Entenda cada classe

### Nível 2: Desenvolvedor
1. `MODELO_CLASSES.md` - Leia completamente
2. `ClassesVendas.java` - Estude o código
3. `FLUXOS_DIAGRAMAS.md` - Entenda a lógica
4. Modifique `ExemploUsoSistema.java` e teste

### Nível 3: Arquiteto
1. `RESUMO_PROJETO.md` - Análise completa
2. `FLUXOS_DIAGRAMAS.md` - Validações e máquina de estados
3. Revise "Extensões Futuras" em `RESUMO_PROJETO.md`
4. Consulte "Próximos Passos" e "Arquitetura"

---

## 🎯 Arquivos Recomendados por Função

### "Só quero usar o código"
```
1. ClassesVendas.java (copiar para seu projeto)
2. ExemploUsoSistema.java (ver como usar)
3. Pronto!
```

### "Preciso entender tudo"
```
1. SUMARIO_ENTREGA.md
2. MODELO_CLASSES.md
3. FLUXOS_DIAGRAMAS.md
4. ClassesVendas.java
5. ExemploUsoSistema.java
```

### "Vou apresentar para meu gerente"
```
1. RESUMO_PROJETO.md (análise executiva)
2. SUMARIO_ENTREGA.md (visão geral)
3. FLUXOS_DIAGRAMAS.md (fluxos de negócio)
```

### "Vou implementar no banco de dados"
```
1. MODELO_CLASSES.md (estrutura de dados)
2. ClassesVendas.java (campos e tipos)
3. FLUXOS_DIAGRAMAS.md (validações)
```

---

## 💻 Como Usar o Código

### Compilação
```bash
cd AtividadeMapa
javac ClassesVendas.java ExemploUsoSistema.java
```

### Execução
```bash
java ExemploUsoSistema
```

### Integração em Seu Projeto
```java
// Copie ClassesVendas.java para seu projeto
import ClassesVendas.*;

// Use as classes
Cliente cliente = new Cliente("João", "Rua A", "123.456.789-00", "joao", "senha", "joao@email.com");
```

### Modificações Comuns

**Adicionar novo status de pedido**
```java
// Em ExemploUsoSistema.java
pedido.status = "CANCELADO"; // Adicione new status
```

**Adicionar novo forma de envio**
```java
FormaEnvio envioExpresso = new FormaEnvio("Expresso", 50.0);
pedido.setFormaEnvio(envioExpresso);
```

**Adicionar novo forma de pagamento**
```java
FormaPagamento pagamentoBoleto = new FormaPagamento("Boleto", "BOLETO");
pedido.setFormaPagamento(pagamentoBoleto);
```

---

## 🔍 Dúvidas Frequentes

### P: Por que há dois jeitos de finalizar o pedido?
**R**: Orçamento permite múltiplas revisões sem comprometer a venda. Pedido é a compra confirmada.

### P: Por que ItemCarrinho é uma classe separada?
**R**: Permite quantidade variável independente do produto. Essencial para flexibilidade.

### P: Como o frete é calculado?
**R**: Peso Total = Σ(Produto.peso × Item.quantidade)  
Frete = Peso Total × FormaEnvio.valorPorQuilo

### P: Posso usar isso em produção?
**R**: Esta é a Fase 1 (modelagem). Fases 2-8 necessárias antes de produção.

### P: Como integro com banco de dados?
**R**: Veja "Próximas Fases" em `RESUMO_PROJETO.md` - Fase 2.

### P: Como integro com gateway de pagamento?
**R**: Implementar em `FormaPagamento.processarPagamento()` - Fase 6.

---

## 📊 Estrutura de Dados Simplificada

```
CLIENTE
├─ dados pessoais (nome, CPF, endereço)
├─ acesso (usuario, senha, email)
├─ CARRINHO
│  └─ ITENS
│     ├─ Produto (nome, peso)
│     └─ Quantidade
└─ PEDIDOS (histórico)
   ├─ ITENS (cópia do carrinho)
   ├─ FORMA ENVIO (Sedex, PAC, etc)
   ├─ FORMA PAGAMENTO (Crédito, PIX, etc)
   └─ STATUS (Orçamento → Pedido → Enviado)
```

---

## 🎓 Conceitos Importantes

### 1. Separação Carrinho ↔ Pedido
- **Carrinho**: Temporário, flexível, sem histórico
- **Pedido**: Permanente, rastreável, com status

### 2. ItemCarrinho
- Conecta Produto com quantidade
- Existe em Carrinho e Pedido
- Permite cálculos de subtotal

### 3. Formas de Envio
- Cada forma tem preço por quilo
- Pedido calcula peso automaticamente
- Custo = Peso × Valor/Quilo

### 4. Estados do Pedido
```
ORCAMENTO → PEDIDO_FINALIZADO → PAGAMENTO_PROCESSADO → ENVIADO → ENTREGUE
```

### 5. Validações
Um pedido NÃO pode ser finalizado sem:
- ❌ Itens (carrinho vazio)
- ❌ Forma de envio
- ❌ Forma de pagamento válida

---

## 🔧 Customizações Comuns

### Trocar unidade de peso
```java
// Em Produto.java - linha XX
private double peso; // mudar para "peso em gramas", etc
```

### Adicionar campo a Cliente
```java
// Em Cliente.java - após email
private String telefone; // novo campo
public String getTelefone() { return telefone; }
```

### Adicionar campo a Produto
```java
// Em Produto.java - após peso
private double preco; // novo campo
private String descricao; // novo campo
```

### Adicionar desconto ao Pedido
```java
// Em Pedido.java
private double desconto;
public void calcularValorTotal() {
    // ... cálculo existente ...
    this.valorTotal -= desconto;
}
```

---

## ✅ Checklist Antes de Implementação

- [ ] Leu `SUMARIO_ENTREGA.md`?
- [ ] Executou `ExemploUsoSistema.java`?
- [ ] Entendeu os 3 fluxos principais?
- [ ] Leu `MODELO_CLASSES.md` completamente?
- [ ] Revisou `FLUXOS_DIAGRAMAS.md`?
- [ ] Testou modificações em `ExemploUsoSistema.java`?
- [ ] Tem um plano para Fase 2 (BD)?

---

## 📞 Recursos

| Recurso | Arquivo |
|---------|---------|
| Visão Geral | `SUMARIO_ENTREGA.md` |
| Especificação Técnica | `MODELO_CLASSES.md` |
| Código-fonte | `ClassesVendas.java` |
| Exemplos | `ExemploUsoSistema.java` |
| Fluxos | `FLUXOS_DIAGRAMAS.md` |
| Análise Completa | `RESUMO_PROJETO.md` |
| Navegação | `INDICE_COMPLETO.md` |
| Este Guia | `GUIA_RAPIDO.md` |

---

## 🎯 Próximos Passos Recomendados

### Curto Prazo (Semana 1)
1. ✅ Entenda o modelo (você está aqui!)
2. Comece Fase 2: Persistência em BD
3. Integre com banco de dados
4. Crie testes unitários

### Médio Prazo (Semanas 2-4)
5. Implemente API REST
6. Configure autenticação
7. Desenvolva interface web
8. Integre gateway de pagamento

### Longo Prazo (Depois)
9. Sistema de recomendação
10. Deploy em produção
11. Monitoramento
12. Melhorias baseadas em feedback

---

## 🎉 Parabéns!

Você tem em mãos uma modelagem completa, testada e pronta para implementação de um sistema de vendas online profissional!

**Próximo passo**: Escolha seu nível de estudo acima e comece! 🚀

---

**Criado em**: 19 de abril de 2026  
**Versão**: 1.0  
**Status**: ✅ Pronto para uso

Boa sorte com o projeto! 🎊
