import java.util.Scanner;

public class Ejercicio2 {
    /**
     * Programa que pide dos números y evalúa cuál es mayor
     * @param numeroA Es uno de los números pedidos al usuario
     * @param numeroB Es el segundo número solicitado al usuario
     * @return Lo que se devuelve
     */
    public static String resultado(double numeroA, double numeroB){
        return (numeroA > numeroB)
                ? "El número " + numeroA + " es mayor que " + numeroB
                : (numeroA < numeroB)
                ? "El número " + numeroB + " es mayor que " + numeroA
                : "Los dos números son iguales";




    }

    public static void main(String[] args){
        System.out.println("Dame un primer número: ");
        double numeroA = new  Scanner(System.in).nextDouble();
        System.out.println("Dame un primer número: ");
        double numeroB = new  Scanner(System.in).nextDouble();

        String salida = resultado( numeroA,  numeroB);
        System.out.println("El resultado es: " + salida);
    }
}
