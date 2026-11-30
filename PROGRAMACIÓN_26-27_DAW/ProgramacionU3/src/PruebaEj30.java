import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PruebaEj30 {
    public static boolean escribirLineaTexto(String nombreArchivo, String texto) {

        try (PrintWriter escritor = new PrintWriter(new FileWriter(nombreArchivo))) {


            escritor.println(texto);

            return true;

        } catch (IOException e) {

            System.out.println("Se ha producido un error al escribir el archivo: " + e.getMessage());
            return false;
        }
    }


    public static void main(String[] args) {
        System.out.println("--- PRUEBA 1: Ruta válida ---");

        String archivo1 = "nota.txt";
        String mensaje1 = "Hola, este es el texto guardado en el ejercicio 30.";

        boolean exito1 = escribirLineaTexto(archivo1, mensaje1);
        System.out.println("¿Archivo creado con éxito?: " + exito1);


        System.out.println("\n--- PRUEBA 2: Ruta inválida (Fallo provocado) ---");

        String archivo2 = "Z:/carpeta_que_no_existe/error.txt";
        String mensaje2 = "Este texto no se podrá guardar.";

        boolean exito2 = escribirLineaTexto(archivo2, mensaje2);
        System.out.println("¿Archivo creado con éxito?: " + exito2);
    }
}
