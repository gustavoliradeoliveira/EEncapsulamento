class Pedido {
    private int numero;
    private double valor;

    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }
}

public class exer9 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 9 ===");

        Pedido pedido = new Pedido(1, 500);

        System.out.println("Número: " + pedido.getNumero());
        System.out.println("Valor: " + pedido.getValor());
    }
}