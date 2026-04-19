public class FormaPagamento {
    private String nome;
    private String tipo;

    public FormaPagamento(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public void processarPagamento() {
        System.out.println("Processando pagamento via " + nome + "...");
    }

    public boolean validar() {
        return !nome.isEmpty() && !tipo.isEmpty();
    }

    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
}
