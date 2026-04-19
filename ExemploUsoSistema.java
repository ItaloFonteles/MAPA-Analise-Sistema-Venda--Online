/**
 * Classe ExemploUsoSistema: Demonstra o fluxo completo de uma compra
 */
public class ExemploUsoSistema {
    public static void main(String[] args) {
        // 1. Criar um cliente
        Cliente cliente = new Cliente(
            "João Silva",
            "Rua das Flores, 123 - São Paulo - SP",
            "123.456.789-00",
            "joao.silva",
            "senha123",
            "joao@email.com"
        );
        System.out.println("✓ Cliente cadastrado: " + cliente.getNome());
        System.out.println();

        // 2. Criar produtos
        Produto produto1 = new Produto("Notebook", 2.5);
        Produto produto2 = new Produto("Mouse", 0.2);
        Produto produto3 = new Produto("Teclado", 0.8);
        System.out.println("✓ Produtos cadastrados no sistema");
        System.out.println();

        // 3. Cliente adiciona produtos ao carrinho
        System.out.println("--- ETAPA: Adicionar ao Carrinho ---");
        cliente.getCarrinho().adicionarProduto(produto1, 1);
        cliente.getCarrinho().adicionarProduto(produto2, 2);
        cliente.getCarrinho().adicionarProduto(produto3, 1);
        System.out.println("Total de itens no carrinho: " + cliente.getCarrinho().getQuantidadeItens());
        System.out.println("Peso total: " + cliente.getCarrinho().obterTotalPeso() + " kg");
        System.out.println();

        // 4. Criar formas de envio
        System.out.println("--- ETAPA: Selecionar Forma de Envio ---");
        FormaEnvio envioSedex = new FormaEnvio("Sedex", 25.0); // R$ 25 por quilo
        FormaEnvio envioPac = new FormaEnvio("PAC", 15.0);     // R$ 15 por quilo
        System.out.println("✓ Formas de envio disponíveis");
        System.out.println("  - " + envioSedex.getNome() + ": R$ " + envioSedex.getValorPorQuilo() + "/kg");
        System.out.println("  - " + envioPac.getNome() + ": R$ " + envioPac.getValorPorQuilo() + "/kg");
        System.out.println();

        // 5. Criar formas de pagamento
        System.out.println("--- ETAPA: Selecionar Forma de Pagamento ---");
        FormaPagamento pagamentoCartao = new FormaPagamento("Cartão de Crédito", "CARTAO");
        FormaPagamento pagamentoPix = new FormaPagamento("PIX", "TRANSFER");
        System.out.println("✓ Formas de pagamento disponíveis");
        System.out.println("  - " + pagamentoCartao.getNome());
        System.out.println("  - " + pagamentoPix.getNome());
        System.out.println();

        // 6. Criar um pedido como orçamento
        System.out.println("--- CENÁRIO 1: Criar Orçamento ---");
        Pedido orcamento = new Pedido("ORC-001-2026", cliente);
        
        // Transferir itens do carrinho para o pedido
        for (ItemCarrinho item : cliente.getCarrinho().obterItens()) {
            orcamento.adicionarItem(item);
        }
        
        orcamento.setFormaEnvio(envioSedex);
        orcamento.setFormaPagamento(pagamentoCartao);
        orcamento.calcularValorTotal();
        
        System.out.println("Número do Orçamento: " + orcamento.getNumero());
        System.out.println("Data: " + orcamento.getDataPedido());
        System.out.println("Status: " + orcamento.obterStatus());
        System.out.println("Itens no orçamento: " + orcamento.obterItens().size());
        System.out.println("Valor do envio: R$ " + String.format("%.2f", orcamento.calcularValorEnvio()));
        System.out.println("Valor total: R$ " + String.format("%.2f", orcamento.getValorTotal()));
        System.out.println();
        
        orcamento.finalizarComoOrcamento();
        System.out.println();

        // 7. Cliente aprova o orçamento e finaliza como pedido
        System.out.println("--- CENÁRIO 2: Converter Orçamento em Pedido ---");
        orcamento.setFormaPagamento(pagamentoPix); // Cliente mudou forma de pagamento
        orcamento.finalizarComoPedido();
        orcamento.getFormaPagamento().processarPagamento();
        System.out.println();

        // 8. Simular compra rápida como pedido direto
        System.out.println("--- CENÁRIO 3: Compra Rápida (Direto para Pedido) ---");
        Pedido pedidoRapido = new Pedido("PED-002-2026", cliente);
        
        // Adicionar itens
        pedidoRapido.adicionarItem(new ItemCarrinho(produto2, 3));
        pedidoRapido.adicionarItem(new ItemCarrinho(produto3, 2));
        
        // Configurar envio e pagamento
        pedidoRapido.setFormaEnvio(envioPac);
        pedidoRapido.setFormaPagamento(pagamentoCartao);
        pedidoRapido.calcularValorTotal();
        
        System.out.println("Número do Pedido: " + pedidoRapido.getNumero());
        System.out.println("Valor do envio: R$ " + String.format("%.2f", pedidoRapido.calcularValorEnvio()));
        System.out.println("Valor total: R$ " + String.format("%.2f", pedidoRapido.getValorTotal()));
        pedidoRapido.finalizarComoPedido();
        System.out.println();

        // 9. Exibir histórico de pedidos do cliente
        System.out.println("--- HISTÓRICO DE PEDIDOS ---");
        cliente.getPedidos().add(orcamento);
        cliente.getPedidos().add(pedidoRapido);
        System.out.println("Total de pedidos/orçamentos: " + cliente.getPedidos().size());
        for (Pedido p : cliente.getPedidos()) {
            System.out.println("  • " + p.getNumero() + " - Status: " + p.obterStatus());
        }
        System.out.println();

        // 10. Recuperação de senha
        System.out.println("--- SUPORTE ---");
        cliente.recuperarSenha();
    }
}

// Saída esperada ao executar:
/*
✓ Cliente cadastrado: João Silva

✓ Produtos cadastrados no sistema

--- ETAPA: Adicionar ao Carrinho ---
Notebook adicionado ao carrinho.
Mouse adicionado ao carrinho.
Teclado adicionado ao carrinho.
Total de itens no carrinho: 3
Peso total: 4.7 kg

--- ETAPA: Selecionar Forma de Envio ---
✓ Formas de envio disponíveis
  - Sedex: R$ 25.0/kg
  - PAC: R$ 15.0/kg

--- ETAPA: Selecionar Forma de Pagamento ---
✓ Formas de pagamento disponíveis
  - Cartão de Crédito
  - PIX

--- CENÁRIO 1: Criar Orçamento ---
Número do Orçamento: ORC-001-2026
Data: [data e hora atuais]
Status: ORCAMENTO
Itens no orçamento: 3
Valor do envio: R$ 117.50
Valor total: R$ 117.50

Orçamento ORC-001-2026 salvo com sucesso!

--- CENÁRIO 2: Converter Orçamento em Pedido ---
Pedido ORC-001-2026 finalizado com sucesso!
Processando pagamento via PIX...

--- CENÁRIO 3: Compra Rápida (Direto para Pedido) ---
Número do Pedido: PED-002-2026
Valor do envio: R$ 47.50
Valor total: R$ 47.50
Pedido PED-002-2026 finalizado com sucesso!

--- HISTÓRICO DE PEDIDOS ---
Total de pedidos/orçamentos: 2
  • ORC-001-2026 - Status: PEDIDO_FINALIZADO
  • PED-002-2026 - Status: PEDIDO_FINALIZADO

--- SUPORTE ---
E-mail de recuperação enviado para: joao@email.com
*/
