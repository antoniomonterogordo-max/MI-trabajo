import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){
        System.out.println("""
                Escribe si quieres crear o leer un archivo
                1- Crear archivo
                2- Leer el archivo""");
        String opcion = new Scanner(System.in).nextLine();
        char operacion = opcion.charAt(0);
        switch (operacion){
            case 1:
                File f1 = new File("Frases.txt");
                try {
                    PrintWriter printWriter = new PrintWriter(f1);
                    printWriter.println("Hoy es un buen día para programar.");
                    printWriter.println("Java es un lenguaje muy versátil.");
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 2:
            default:
                System.out.println("Opción incorrecta");
        }
    }
}
