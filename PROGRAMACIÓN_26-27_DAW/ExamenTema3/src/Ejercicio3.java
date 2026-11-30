import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args){
        System.out.println("""
                1. Regristrar persona
                2. Consultar persona""");
        int opción = new Scanner(System.in).nextInt();
        if (opción == 1 || opción == 2){
            System.out.println("Nombre de la persona:");
            String nombre = new Scanner(System.in).nextLine();
            System.out.println("DNI de la persona:");
            String DNI = new Scanner(System.in).nextLine();
            System.out.println("Edad de la persona:");
            int edad = new Scanner(System.in).nextInt();
            if (opción == 1){

                File file = new File("datos_personales.txt");
                System.out.println("Nombre: " + nombre);
                System.out.println(DNI + "-" + edad);
            }else {
                File file = new File("Datos_personales.txt");
                if (file.exists()){
                    System.out.println("Nombre: " + nombre);
                    System.out.println("DNI: " + DNI);
                    System.out.println("Edad: " + edad);
                }else {
                    System.out.println("El archivo no exite");
                }
            }

        }else {
            System.out.println("Opción no correcta");
        }
    }
}
