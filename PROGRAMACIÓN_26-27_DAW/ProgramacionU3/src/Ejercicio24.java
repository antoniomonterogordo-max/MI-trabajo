import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args){
        System.out.println("¿Cual es tu peso con dos decimales?");
        String nombre = new Scanner(System.in).nextLine();
        if (nombre.matches("\\d+\\.\\d{2}")) {
            System.out.println("El texto introducido tiene formato de número con dos decimales positivo.");
        } else {
            System.out.println("El texto introducido no tiene formato de número con dos decimales positivo.");
        }
    }
}
