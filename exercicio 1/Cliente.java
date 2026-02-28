public class Cliente {
    String nome;
    int filmesPendentes;
    String telefone;

     void verificarPendencias() {
        if (filmesPendentes > 5) {
            System.out.println("O cliente " + nome + " tem " + filmesPendentes + " pendências e está bloqueado. Ligar no telefone: " + telefone);
        } else {
            System.out.println("O cliente " + nome + " está regular.");
        }
    }

    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.nome = "Paulo";
        cliente.telefone = "(42) 99983-2742";
        cliente.filmesPendentes = 12;
        cliente.verificarPendencias();

        Filme filme = new Filme();
        filme.titulo = "Mad Max: Estrada da Fúria";
        filme.disponivel = false;
        filme.atualizarStatus(true); 

       
        Locacao locacao = new Locacao();
        locacao.valorBase = 15.0;
        locacao.diasAtraso = 12;
        locacao.calcularMulta();
    }
}