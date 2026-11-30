import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio44 {
    public static void main(String[] args){
        System.out.println("Introduce la ruta del archivo");
        String ruta = new Scanner(System.in).nextLine();
        File file = new File(ruta);

        if (file.exists() == false){
            System.out.println("No existe el archivo");
        }else {
            try {
                Desktop.getDesktop().open(file);
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e.getMessage());
            }
        }
    }
}
