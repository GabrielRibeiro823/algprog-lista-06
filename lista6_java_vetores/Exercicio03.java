package lista6_java_vetores;

public class Exercicio03 {
    public static void main(String[] args) {
        double[] nota = {9.2, 8.6, 10, 5.6};
        double soma = 0;

        for (double num : nota) {
            soma += num;
            System.out.println("Notas: "+num);
        }
        double media = soma / nota.length;
        System.out.println("Soma das Nota: "+soma+" e a media é "+media);

    }
}
