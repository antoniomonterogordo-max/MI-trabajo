import java.util.Scanner;

public class Ejercicio8 {

    public static void saludar(String nombre) {
        System.out.println("¡Bienvenido al curso " + nombre + "!");
    }

    public static void main(String[] args) {

        System.out.print("Introduce tu nombre: ");
        String nombreUsuario = new Scanner(System.in).nextLine();

        saludar(nombreUsuario);

    }
}
