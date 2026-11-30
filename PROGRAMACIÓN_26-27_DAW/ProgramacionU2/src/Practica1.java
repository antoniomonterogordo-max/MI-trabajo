import java.util.Scanner;

public class Practica1 {
    public static String resultado(boolean palabra){
        return palabra? "Si": "No";
    }
    public static void main(String[] args){
        System.out.println("Pon true o false: ");
        boolean palabra = new Scanner(System.in).nextBoolean();

        System.out.println("El resultado es: " + resultado(palabra));
    }
}
