public class Locacao {
    double valorBase;
    int diasAtraso;

     void calcularMulta() {
        double multa = diasAtraso * 5.0;
        System.out.println("Valor da locação: " + valorBase + " | Multa por atraso: " + multa);
    }
}