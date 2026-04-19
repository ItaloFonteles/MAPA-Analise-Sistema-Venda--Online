public class FormaEnvio {
    private String nome;
    private double valorPorQuilo;

    public FormaEnvio(String nome, double valorPorQuilo) {
        this.nome = nome;
        this.valorPorQuilo = valorPorQuilo;
    }

    public double calcularCusto(double pesoTotal) {
        return pesoTotal * valorPorQuilo;
    }

    public String getNome() { return nome; }
    public double getValorPorQuilo() { return valorPorQuilo; }
}
