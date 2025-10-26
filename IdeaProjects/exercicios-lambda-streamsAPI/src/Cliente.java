public class Cliente {
    private String nome;
    private int idade;
    private double valorGasto;

    public Cliente(String nome, int idade, double valorGasto) {
        this.nome = nome;
        this.idade = idade;
        this.valorGasto = valorGasto;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getValorGasto() {
        return valorGasto;
    }

    @Override
    public String toString() {
        return nome + " - " + idade + " anos - R$ " + valorGasto;
    }
}
