class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario + (salario * 0.10);
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
}

public class exer6 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 6 ===");

        Funcionario func = new Funcionario("Ana", 2000);

        System.out.println("Funcionário: " + func.getNome());
        System.out.println("Salário com bônus: " + func.getSalario());
    }
}