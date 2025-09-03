import java.util.Scanner;

public class Tela {
    Scanner ler = new Scanner(System.in);

    public void apresentacao() {
        System.out.println("===== Calculo da média de 3 notas =====");
    }

    public double pedirDouble(String msg) {
        System.out.println(msg);
        return ler.nextDouble();
    }

    public void exibir(double media, String situacao) {
        System.out.println("\nMédia final: " + media);
        System.out.println("Situação: " + situacao);
    }
}