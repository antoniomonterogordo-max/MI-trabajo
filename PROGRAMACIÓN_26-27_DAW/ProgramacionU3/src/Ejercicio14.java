import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args){
        System.out.println("Dame una frase");
        String frase = new Scanner(System.in).nextLine();
        int letra = frase.length() / 2;
        char fraseMitad = frase.charAt(letra);
        System.out.println("La letra de mitad es: " + fraseMitad);
    }
}
