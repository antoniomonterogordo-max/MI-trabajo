import java.io.File;
import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args){
        System.out.println("Cual es la ruta del directorio");
        String d1 = new Scanner(System.in).nextLine();
        File f1 = new File(d1);
        if (f1.exists() && f1.isFile()){
            double longitudBytes = f1.length();
            double longitudMBytes = longitudBytes/1000;
            System.out.println("Longitud en bytes de: " + longitudBytes + " bytes.");
            System.out.println("Longitud en Megabytes: " + longitudMBytes + " megabytes.");
        }else {
            System.out.println("No ha sido posible");
        }
    }
}
