public class Boletim {
    public double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;

    }

    public String verificacao(double media) {
        if (media >= 7.0) { // Pode ajustar o critério de aprovação aqui
            return "Aprovado";
        } else {
            return "Reprovado";
        }

    }

}
