class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo inválido!");
            this.saldo = 0;
        }
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}

public class exer4 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 4 ===");

        ContaBancaria conta2 = new ContaBancaria("Carlos", -50);

        System.out.println("Titular: " + conta2.getTitular());
        System.out.println("Saldo: " + conta2.getSaldo());
    }
}