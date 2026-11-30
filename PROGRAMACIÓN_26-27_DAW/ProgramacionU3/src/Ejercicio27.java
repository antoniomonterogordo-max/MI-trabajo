import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio27 {
    public static void main(String[] args){
        try {
            Scanner teclado = new Scanner(System.in);

            System.out.println("Introduce la ruta o nombre del archivo:");
            String ruta = teclado.nextLine();

            System.out.println("Dame dos frases:");
            String frase1 = teclado.nextLine();
            String frase2 = teclado.nextLine();

            PrintWriter lista = new PrintWriter(ruta);
            lista.println(frase1);
            lista.println(frase2);
            lista.close();

            System.out.println("Frases guardadas correctamente.");
        }catch (Exception e){
            System.out.println("Se ha producido un error: " + e.getMessage());
        }
    }
}
