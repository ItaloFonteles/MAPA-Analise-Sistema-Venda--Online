public class Produto {
    private String nome;
    private double peso;

    public Produto(String nome, double peso) {
        this.nome = nome;
        this.peso = peso;
    }

    public void obterInformacoes() {
        System.out.println("Produto: " + nome + ", Peso: " + peso + "kg");
    }

    public String getNome() { return nome; }
    public double getPeso() { return peso; }
}
