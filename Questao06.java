import java.util.*;

public class Questao06 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("digite valor a");
        int a = leitor.nextInt();
        leitor.nextLine();

        for (int i = 1; i<= a; i++ ){
            System.out.print(i+" ");
        }

        leitor.close();
    }

}
