import java.io.*;
import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        boolean evento = true;
        while(evento){
            System.out.println("""
                a) Añadir nuevo alumno
                b) Ver los datos de un alumno
                c) Salir""");
            String opcion = new Scanner(System.in).nextLine();
            if(opcion.equalsIgnoreCase("a")){
                System.out.println("DNI: ");
                String DNI = new Scanner(System.in).nextLine();

                System.out.println("Nombre: ");
                String nombre = new Scanner(System.in).nextLine();

                System.out.println("Dirección: ");
                String dirección = new Scanner(System.in).nextLine();

                System.out.println("Teléfono: ");
                int teléfono = new Scanner(System.in).nextInt();
                try {
                    PrintWriter printWriter = new PrintWriter(DNI + ".txt");
                    printWriter.println(nombre);
                    printWriter.println(dirección);
                    printWriter.println(teléfono);
                    printWriter.close();
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            } else if (opcion.equalsIgnoreCase("b")) {
                System.out.println("DNI: ");
                String DNI = new Scanner(System.in).nextLine();
                try {
                    FileReader fileReader = new FileReader(DNI + ".txt");
                    BufferedReader bufferedReader = new BufferedReader(fileReader);

                    System.out.println("Nombre: " + bufferedReader.readLine());
                    System.out.println("Dirección: " + bufferedReader.readLine());
                    System.out.println("Teléfono: " + bufferedReader.readLine());

                    bufferedReader.close();
                } catch (IOException e) {
                    System.out.println("No existe ningún alumno con ese DNI");
                }

            } else if (opcion.equalsIgnoreCase("c")) {
                evento = false;
                System.out.println("Programa finalizado");

            } else {
                System.out.println("Opción no válida");
            }
        }
    }
}
