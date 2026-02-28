public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Carlos", 20);
        Treino treino = new Treino("Hipertrofia", 60);
        Professor professor = new Professor("Marcos", "12345-G/PR");

        professor.montarTreino();
        treino.exibirTreino();
        aluno.realizarTreino();
    }
}