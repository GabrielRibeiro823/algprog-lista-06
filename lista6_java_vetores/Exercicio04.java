package lista6_java_vetores;

public class Exercicio04 {
    public static void main(String[] args) {
        char[] consoantes = {'b', 'c', 'a', 'l', 's', 'e', 'm', 'n', 'u', 'z'};
        int cont = 0;

        for (char letras : consoantes){
            if (letras != 'a' && letras != 'e' && letras != 'i' && letras != 'o' && letras != 'u') {
                System.out.println(letras);
                cont += 1;
            }
        }
        System.out.println("A quantidade total de consoantes é "+cont);
    }
}
