import java.util.Scanner;
import java.util.StringTokenizer;

public class Ejercicio9 {
    public static void main(String[] args) {
        System.out.println("Escribe una frase: ");
        String frase = new Scanner(System.in).nextLine();
        StringTokenizer stkn = new StringTokenizer(frase);
        while(stkn.hasMoreTokens()){
            System.out.println(stkn.nextToken());
        }
    }
}
