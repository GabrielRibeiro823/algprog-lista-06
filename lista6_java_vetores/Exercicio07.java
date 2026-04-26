package lista6_java_vetores;

public class Exercicio07 {
    public static void main(String[] args) {
        int[] numeros = {4, 7, 9, 10, 8};
        int soma = 0;
        int multiplicacao = 1;
        for (int num : numeros){
            System.out.print(num+" ");
        }
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
            multiplicacao *= numeros[i];
        }

        System.out.println("\nSoma dos numeros: "+soma);
        System.out.println("mutiplicaçao dos numeros: "+multiplicacao);

    }
}
