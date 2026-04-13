class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;

        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido!");
            this.preco = 0;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

public class exer7 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 7 ===");

        Produto prod2 = new Produto("Mouse", -10);

        System.out.println("Produto: " + prod2.getNome());
        System.out.println("Preço: " + prod2.getPreco());
    }
}