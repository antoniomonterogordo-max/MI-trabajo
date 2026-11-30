import java.util.Scanner;

public class Ejercicio4 {
    public static boolean notaCorrecta(int numeroIntroducido){
        return ((numeroIntroducido >= 0) && (numeroIntroducido <= 10));



    }
    public static void main(String[] args){
        System.out.println("Pon un número del 1 al 10: ");
        int numeroIntroducido = new Scanner(System.in).nextInt();

        System.out.println("El resultado es " + notaCorrecta(numeroIntroducido));
    }
}
