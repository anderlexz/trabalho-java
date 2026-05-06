import java.util.Scanner;

public class Questao04 {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        System.out.println("Olá, informe sua idade para entrar");
        double idade = entrada.nextDouble();
        
        if (idade>= 18){
            System.out.println("Maior de idade, pode entrar");
         } else{ 
            System.out.println("Menor de idade não pode entrar");
        }

        entrada.close();

    }
    
}
