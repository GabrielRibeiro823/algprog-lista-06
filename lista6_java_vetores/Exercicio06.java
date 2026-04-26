package lista6_java_vetores;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] mediaAlunos = new double[10];
        int cont = 0;


        for (int i = 0; i < 10; i++) {
            double soma = 0;
            System.out.println("Aluno " + (i + 1));
            for (int j = 0; j < 4; j++) {

                System.out.println("Digite suas 4 notas " + (j + 1) + "°: ");
                double notas = sc.nextDouble();
                soma += notas;
            }
            double media = soma / 4;
            mediaAlunos[i] = media;

            if (media >= 7) {
                cont++;
            }
        }
        System.out.println("Quantidade de alunos com média >= 7: " + cont);
    }
}
