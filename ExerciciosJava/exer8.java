class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome, double nota) {
        this.nome = nome;

        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida!");
            this.nota = 0;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getNota() {
        return nota;
    }
}

public class exer8 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 8 ===");

        Aluno aluno2 = new Aluno("Pedro", 15); // inválido

        System.out.println("Aluno: " + aluno2.getNome());
        System.out.println("Nota: " + aluno2.getNota());
    }
}