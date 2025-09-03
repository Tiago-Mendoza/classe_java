public class app {
    public static void main(String[] args) {
        Tela terminal = new Tela();
        Boletim bo = new Boletim();

        // entrada de dados

        terminal.apresentacao();
        double n1 = terminal.pedirDouble("Digite a primeira nota:");
        double n2 = terminal.pedirDouble("Digite a primeira nota:");
        double n3 = terminal.pedirDouble("Digite a primeira nota:");

        // processamento

        double media = bo.calcularMedia(n1, n2, n3);
        String situacao = bo.verificacao(media);

        // saída

        terminal.exibir(media, situacao);

    }
}
