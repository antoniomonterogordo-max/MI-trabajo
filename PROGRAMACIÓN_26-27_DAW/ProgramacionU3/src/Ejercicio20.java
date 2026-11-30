import java.io.File;
import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        System.out.println("Cual es la ruta del directorio");
        String d1 = new Scanner(System.in).nextLine();
        File f1 = new File(d1);
        if (f1.isDirectory()) {
            System.out.println("La ruta introducida corresponde a un directorio");
        } else if (f1.isFile()) {
            long bytes = f1.length();
            System.out.println("La ruta introducida es un archivo de tamaño " + bytes + " bytes. ¿Desea borrarlo (si/no)?");
            String respuesta = new Scanner(System.in).nextLine();

            if (respuesta.equalsIgnoreCase("si")) {
                boolean borradoExitoso = f1.delete();

                if (borradoExitoso) {
                    System.out.println("El archivo se ha borrado correctamente.");
                } else {
                    System.out.println("Se ha producido un error al borrar el archivo.");
                }
            } else {
                System.out.println("Borrado cancelado");
            }
        } else {
            System.out.println("El elemento indicado en la ruta no existe.");
        }

    }
}