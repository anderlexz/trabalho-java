import java.util.*;

public class Questao07 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("digite valor a");
        int a = leitor.nextInt();
        leitor.nextLine();

        int soma = 0;

        for (int i = 1; i <= a; i++) {
            soma+=i ;
        }

        System.out.println("A soma dos numeros de 1 a " + a +"="+ soma);

        leitor.close();

    }
}