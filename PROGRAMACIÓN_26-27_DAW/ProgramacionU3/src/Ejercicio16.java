import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args){
        System.out.println("Ponme una cadena de texto: ");
        String cadena1 = new Scanner(System.in).nextLine();
        System.out.println("Ponme otra cadena de texto: ");
        String cadena2 = new Scanner(System.in).nextLine();
        boolean incluido = cadena1.indexOf(cadena2) != -1;
        if (incluido){
            System.out.println("Tienen algo en común");
        }else{
            System.out.println("No tienen nada en comun");
        }
    }
}
