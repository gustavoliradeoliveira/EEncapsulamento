class Aluno {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }
}
public class exer1 {    
    public static void main(String[] args) {

        System.out.println("=== EXERCÍCIO 1 ===");
        Aluno aluno1 = new Aluno();
        aluno1.setNome("João");
        aluno1.setIdade(-5); // inválido
        aluno1.setIdade(20);
        System.out.println(aluno1.getNome() + " - " + aluno1.getIdade());

    }
}