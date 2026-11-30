import java.util.Locale;
import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args){
        System.out.println("Ponme tu nombre");
        String nombre = new Scanner(System.in).nextLine();
        String mayuscula = nombre.toUpperCase(Locale.ROOT);
        System.out.println("Tu nombre en mayúscula es: " + mayuscula);
        String miniscula = nombre.toLowerCase(Locale.ROOT);
        System.out.println("Tu nombre en miniscula es: " + miniscula);
        int letra = nombre.length();
        System.out.println("Tu nombre letra a letra es: " + letra);
    }
}
