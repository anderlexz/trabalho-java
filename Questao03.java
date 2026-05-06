import java.util.Scanner;

public class Questao03 {

    public static void main(String[] args) {
        
        
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("digite valor a");
         double a = leitor.nextDouble();
         leitor.nextLine();
        
        System.out.println("digite valor b");
         double b = leitor.nextDouble();
         leitor.nextLine();

        double soma= a +b;
        
        double subtracao= a - b;

        double multiplicacao= a*b;

        double divisao= a/b;

        System.out.println("soma= " + soma);
        System.out.println("subtração= " + subtracao);
        System.out.println("multiplicação= " + multiplicacao);
        System.out.println("divisão= " + divisao);

        leitor.close();
    }
    
}
