package lista6_java_vetores;

public class Exercicio02 {
    public static void main(String[] args) {
        double[] numero = {5.9, 3.1, 2.5, 1.1, 7.9, 3.8, 4.3, 9.4, 10.1, 6.2};

        //for invertendo o vetor para ler de tras pra frente
        for (int i = numero.length - 1; i >= 0; i--) {
            System.out.println(numero[i]);
        }
    }
}
