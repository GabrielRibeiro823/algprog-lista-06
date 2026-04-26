package lista6_java_vetores;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numPrincipais = new int[20];
        int[] par = new int[20];
        int[] impar = new int[20];

        int contPar = 0;
        int contImpar = 0;

        for (int i = 0; i < numPrincipais.length; i++) {
            System.out.println("Digite um numero: ");
            numPrincipais[i] = sc.nextInt();

            if (numPrincipais[i] % 2 == 0) {
                par[contPar] = numPrincipais[i];
                contPar++;
            } else {
                impar[contImpar] = numPrincipais[i];
                contImpar++;
            }
        }
        for (int num : numPrincipais) {
            System.out.println("Numeros digitados: "+num);
        }
        for (int i = 0; i < contPar; i++) {
            System.out.println("Pares: " + par[i]);
        }
        for (int i = 0; i < contImpar; i++) {
            System.out.println("Impares: " + impar[i]);
        }
    }
}
