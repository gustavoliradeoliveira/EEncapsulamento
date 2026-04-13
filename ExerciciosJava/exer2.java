class ContaBancaria {
    private String titular;
    private double saldo;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo inválido!");
        }
    }
}

public class exer2 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 2 ===");

        ContaBancaria conta1 = new ContaBancaria();
        conta1.setTitular("Maria");
        conta1.setSaldo(-100); // inválido
        conta1.setSaldo(500);

        System.out.println(conta1.getTitular() + " - Saldo: " + conta1.getSaldo());
    }
}