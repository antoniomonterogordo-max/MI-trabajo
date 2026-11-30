import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        System.out.println("¿Cuál es tu nombre?");
        String nombre = new Scanner(System.in).nextLine();

        System.out.println("¿Cuál es tu dominio?");
        String dominio = new Scanner(System.in).nextLine();

        if (dominio.endsWith(".com") || dominio.endsWith(".es")) {
            String correo = nombre + "@" + dominio;
            System.out.println("Tu correo es: " + correo);
        } else {
            System.out.println("El dominio es incorrecto");
        }
    }
}
