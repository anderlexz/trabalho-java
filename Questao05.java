import java.util.*;

public class Questao05 {

    public static void main(String[] args) {
      
         System.out.println("Informe 3 numeros para fazer a media aritmética");

        Scanner entrada = new Scanner(System.in);

        System.out.println("digite valor 1");
        double valor1 = entrada.nextDouble();
        entrada.nextLine();

        System.out.println("digite valor 2");
        double valor2 = entrada.nextDouble();
        entrada.nextLine();

        System.out.println("digite valor 3");
        double valor3 = entrada.nextDouble();
        entrada.nextLine();

        double soma= valor1+valor2+valor3;
        double media= soma/3;

        if (media>= 7) {
            System.out.println(media + " Está aprovado");
        } else{
            System.out.println(media + "Está reprovado");
        }
        
        entrada.close();
    }
    
}
