import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args){
        System.out.println("Dime tu edad");
        String nombre = new Scanner(System.in).nextLine();
        if (nombre.matches("[-]?\\d+")){
            if (nombre.matches("\\d+")){
                System.out.println("Te sale positivo");
            } else {
                System.out.println("Te sale negativo");
            }
        } else {
            System.out.println("Mal introducido");
        }

    }
}
