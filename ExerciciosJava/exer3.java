class Produto {
    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido!");
        }
    }
}

public class exer3 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 3 ===");

        Produto prod1 = new Produto();
        prod1.setNome("Notebook");
        prod1.setPreco(-2000); // inválido
        prod1.setPreco(3500);

        System.out.println(prod1.getNome() + " - " + prod1.getPreco());
    }
}