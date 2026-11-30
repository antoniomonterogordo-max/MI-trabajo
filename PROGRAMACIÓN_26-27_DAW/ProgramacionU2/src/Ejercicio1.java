import java.util.Scanner;

public class Ejercicio1 {
    public static int resultado(int numelegido) {

        return numelegido * numelegido * numelegido;
    }

    public static void main(String[] args) {

        System.out.println("Elige un número (ejemplo: 5, 8, 26, 0, -3 o 9):");
        int numelegido = new Scanner(System.in).nextInt();

        int cubo = resultado(numelegido);
        System.out.println("El resultado es: " + cubo);
    }
}
