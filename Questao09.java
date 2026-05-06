import java.util.*;

public class Questao09 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int numeros = 10;

        System.out.println("Digite 10 numeros inteiros");

        for (int i = 1; i <= numeros; i++) {
            System.out.println(i + "º número: ");
            int numero = entrada.nextInt();

            if (numero > maior) {
                maior = numero;

            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("-------------------------");
        System.out.println("O maior valor é: " + maior);
        System.out.println("O menor valor é: " + menor);

        entrada.close();

    }

}
