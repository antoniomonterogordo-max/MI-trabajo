import java.io.File;
import java.util.Scanner;

public class Ejercicio28 {
    public static void main(String[] args) {
        try {
            File archivo = new File("d:/frase.txt");

            Scanner lector = new Scanner(archivo);

            System.out.println("Frases leídas del archivo:");

            if (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }

            if (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }

            lector.close();

        } catch (Exception e) {
            System.out.println("Se ha producido un error al leer el archivo: " + e.getMessage());
        }
    }
}
