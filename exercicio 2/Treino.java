public class Treino {
    String tipo;
    int duracao; // em minutos

    public Treino(String tipo, int duracao) {
        this.tipo = tipo;
        this.duracao = duracao;
    }

    public void exibirTreino() {
        System.out.println("Treino: " + tipo);
        System.out.println("Duração: " + duracao + " minutos");
    }
}