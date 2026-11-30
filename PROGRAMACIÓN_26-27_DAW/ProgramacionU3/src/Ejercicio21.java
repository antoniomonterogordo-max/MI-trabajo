import java.io.File;
import java.util.Scanner;

public class Ejercicio21 {

    public static double obtenerTamañoArchivo(String existe, char letra) {
        File f1 = new File(existe);

        if (f1.exists() && f1.isFile()) {
            long bytes = f1.length();

            if (letra == 'b' || letra == 'B') {
                return bytes;
            } else if (letra == 'k' || letra == 'K') {
                return bytes / 1024;
            } else if (letra == 'm' || letra == 'M') {
                return bytes / (1024 * 1024);
            } else if (letra == 'g' || letra == 'G') {
                return  bytes / (1024 * 1024 * 1024);
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {


        System.out.println("¿Cuál es la ruta del archivo?");
        String ruta = new Scanner(System.in).nextLine();

        System.out.println("¿En qué unidad deseas ver el tamaño? (B: bytes, K: KB, M: MB, G: GB)");
        char peso = new Scanner(System.in).next().charAt(0);

        double resultado = obtenerTamañoArchivo(ruta, peso);

        if (resultado == -1) {
            System.out.println("El archivo no existe, no es válido o el carácter introducido es incorrecto (-1).");
        } else {
            System.out.println("El tamaño del archivo es: " + resultado);
        }
    }
}
