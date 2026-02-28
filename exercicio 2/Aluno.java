public class Aluno {
    String nome;
    int idade;
    boolean treinoConcluido;

    public Aluno(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.treinoConcluido = false;
    }

    public void realizarTreino() {
        treinoConcluido = true;
        System.out.println("Treino realizado com sucesso!");
    }
}