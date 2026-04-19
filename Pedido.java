import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String numero;
    private LocalDateTime dataPedido;
    private String status;
    private double valorTotal;
    private List<ItemCarrinho> itens;
    private FormaEnvio formaEnvio;
    private FormaPagamento formaPagamento;
    private Cliente cliente;

    public Pedido(String numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.dataPedido = LocalDateTime.now();
        this.status = "ORCAMENTO";
        this.itens = new ArrayList<>();
        this.valorTotal = 0.0;
    }

    public void finalizarComoPedido() {
        if (validarPedido()) {
            this.status = "PEDIDO_FINALIZADO";
            System.out.println("Pedido " + numero + " finalizado com sucesso!");
        } else {
            System.out.println("Erro: Pedido incompleto. Verifique todos os campos.");
        }
    }

    public void finalizarComoOrcamento() {
        this.status = "ORCAMENTO";
        System.out.println("Orçamento " + numero + " salvo com sucesso!");
    }

    public String obterStatus() { return status; }

    public double calcularValorEnvio() {
        if (formaEnvio == null) return 0.0;
        double pesoTotal = 0;
        for (ItemCarrinho item : itens) {
            pesoTotal += item.getProduto().getPeso() * item.getQuantidade();
        }
        return formaEnvio.calcularCusto(pesoTotal);
    }

    public List<ItemCarrinho> obterItens() { return new ArrayList<>(itens); }

    public void adicionarItem(ItemCarrinho item) { itens.add(item); }

    public void calcularValorTotal() {
        double subtotal = 0;
        for (ItemCarrinho item : itens) {
            subtotal += item.getQuantidade() * 10.0;
        }
        this.valorTotal = subtotal + calcularValorEnvio();
    }

    private boolean validarPedido() {
        return !itens.isEmpty() && formaEnvio != null &&
               formaPagamento != null && formaPagamento.validar();
    }

    public String getNumero() { return numero; }
    public LocalDateTime getDataPedido() { return dataPedido; }
    public double getValorTotal() { return valorTotal; }
    public void setFormaEnvio(FormaEnvio formaEnvio) { this.formaEnvio = formaEnvio; }
    public void setFormaPagamento(FormaPagamento formaPagamento) { this.formaPagamento = formaPagamento; }
    public FormaEnvio getFormaEnvio() { return formaEnvio; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
}
