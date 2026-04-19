import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private LocalDateTime dataCriacao;
    private List<ItemCarrinho> itens;

    public CarrinhoCompras() {
        this.dataCriacao = LocalDateTime.now();
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        for (ItemCarrinho item : itens) {
            if (item.getProduto().getNome().equals(produto.getNome())) {
                item.setQuantidade(item.getQuantidade() + quantidade);
                return;
            }
        }
        itens.add(new ItemCarrinho(produto, quantidade));
        System.out.println(produto.getNome() + " adicionado ao carrinho.");
    }

    public void removerProduto(Produto produto) {
        itens.removeIf(item -> item.getProduto().getNome().equals(produto.getNome()));
        System.out.println(produto.getNome() + " removido do carrinho.");
    }

    public double obterTotalPeso() {
        double pesoTotal = 0;
        for (ItemCarrinho item : itens) {
            pesoTotal += item.getProduto().getPeso() * item.getQuantidade();
        }
        return pesoTotal;
    }

    public List<ItemCarrinho> obterItens() {
        return new ArrayList<>(itens);
    }

    public void limpar() {
        itens.clear();
        System.out.println("Carrinho limpo.");
    }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public int getQuantidadeItens() { return itens.size(); }
}
