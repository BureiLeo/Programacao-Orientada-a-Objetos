public class Professor {
    String nome;
    String cref;

    public Professor(String nome, String cref) {
        this.nome = nome;
        this.cref = cref;
    }

    public void montarTreino() {
        System.out.println("Professor montou um novo treino para o aluno.");
    }
}