class Usuario {
    private String nome;
    private String email;
    private String senha;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;

        if (senha.length() >= 6) {
            this.senha = senha;
        } else {
            System.out.println("Senha inválida! Deve ter pelo menos 6 caracteres.");
            this.senha = "123456";
        }
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}

public class exer10 {
    public static void main(String[] args) {

        System.out.println("\n=== EXERCÍCIO 10 ===");

        Usuario user = new Usuario("Gustavo", "email@email.com", "123");

        System.out.println("Nome: " + user.getNome());
        System.out.println("Email: " + user.getEmail());
    }
}