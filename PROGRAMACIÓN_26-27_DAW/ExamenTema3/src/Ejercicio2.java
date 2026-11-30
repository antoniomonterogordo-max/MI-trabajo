import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
        System.out.println("Dame tu DNI");
        String DNI = new Scanner(System.in).nextLine();
        if(DNI.matches("\\d{8}[A-Z]{1}")){
            System.out.println("Correcto");
            System.out.println("Con número de DNI " + DNI.substring(0, 7));
            System.out.println("Con la letra " + DNI.substring(8));
        }else {
            System.out.println("Incorrecto");
        }
        String letrasDNI = "TRWAGMYFPDXBNJZSQVHLCKE";
        int longgitud = DNI.length();
        int numero = longgitud%23;
        char posicion = letrasDNI.charAt(numero);
        System.out.println("Ha coincidido con la letra " + posicion);
    }
}
