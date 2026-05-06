import java.util.*;

public class Questao08 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        int soma = 0;
        for (int i = 1; i <= 10; i++) {
            soma = i; //falta o sinal de "+" antes do sinal "=" entra a soma e o i
        }
    
        soma=0;
        for (int i = 1; i <= 10; i++) {
            soma+=i ;
        }

        System.out.println(soma);

        leitor.close();

    }

}
