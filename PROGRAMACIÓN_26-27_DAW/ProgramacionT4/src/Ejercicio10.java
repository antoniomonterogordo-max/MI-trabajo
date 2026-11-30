import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        double S = 5;
        double A = 3;
        System.out.println("Dame el valor de N");
        Double N = new Scanner(System.in).nextDouble();
        S = 0.5 * (A + N / A);
        // Math.abs hace la diferencia
        while (Math.abs(S - A) >= 0.000001) {
            A = S;
            S = 0.5 * (A + N / A);
        }

        System.out.println("La raíz cuadrada aproximada de " + N + " es " + S);
    }
}
