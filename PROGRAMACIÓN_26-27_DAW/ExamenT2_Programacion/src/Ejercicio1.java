import java.util.Scanner;

public class Ejercicio1 {
    public static String resultado(int num){
        return (num <63)? "Muy baja": (num<=127)? "Baja": (num<=191)? "Media":
                (num<=255)? "Alta": "Intensidad no válida";
    }
    public static void color(){
        System.out.println("¿Cual es el color? ");
        String color = new Scanner(System.in).nextLine();
        System.out.println("Cual es la intensidad ");
        int numero = new Scanner(System.in).nextInt();

        System.out.println("El color " + color + " tiene intensidad " + resultado(numero));
    }
    public static void main(String[] args){
        System.out.println("Dime un numero de 0 a 255");
        int numero = new Scanner(System.in).nextInt();
        System.out.println("El resultado es: " + resultado(numero));

        color();

    }
}
