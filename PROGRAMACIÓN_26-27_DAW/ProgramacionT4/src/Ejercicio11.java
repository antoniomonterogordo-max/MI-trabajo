import java.io.*;
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta del archivo de texto");
        String ruta = new Scanner(System.in).nextLine();

        try {
            FileReader fileReader = new FileReader(ruta);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String linea = bufferedReader.readLine();
            while (linea != null) {
                System.out.println(linea);
                linea = bufferedReader.readLine();
            }

            bufferedReader.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
