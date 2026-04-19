import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String endereco;
    private String cpf;
    private String usuario;
    private String senha;
    private String email;
    private CarrinhoCompras carrinho;
    private List<Pedido> pedidos;

    public Cliente(String nome, String endereco, String cpf, String usuario, String senha, String email) {
        this.nome = nome;
        this.endereco = endereco;
        this.cpf = cpf;
        this.usuario = usuario;
        this.senha = senha;
        this.email = email;
        this.carrinho = new CarrinhoCompras();
        this.pedidos = new ArrayList<>();
    }

    public void alterarPerfil(String nome, String endereco, String email) {
        this.nome = nome;
        this.endereco = endereco;
        this.email = email;
    }

    public void recuperarSenha() {
        System.out.println("E-mail de recuperação enviado para: " + email);
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getCpf() { return cpf; }
    public String getUsuario() { return usuario; }
    public String getEmail() { return email; }
    public CarrinhoCompras getCarrinho() { return carrinho; }
    public List<Pedido> getPedidos() { return pedidos; }

    public void setSenha(String senha) { this.senha = senha; }
}
