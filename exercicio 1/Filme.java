public class Filme {
    String titulo;
    boolean disponivel;

     void atualizarStatus(boolean novoStatus) {
        disponivel = novoStatus;
        System.out.println("Filme: " + titulo + " | Disponível: " + disponivel);
    }
}