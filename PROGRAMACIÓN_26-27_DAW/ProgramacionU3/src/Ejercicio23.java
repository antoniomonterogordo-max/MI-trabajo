import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args){
        System.out.println("Cuanto dinero te sale en la renta a devolver/pagar");
        System.out.println("(Numero positivo devolver, negativo pagar)");
        String nombre = new Scanner(System.in).nextLine();
        if (nombre.matches("[-]?\\d+")){
            if (nombre.matches("\\d+")){
                System.out.println("Te sale a devolver");
            } else {
                System.out.println("Te sale a pagar");
            }
        } else {
            System.out.println("Mal introducido");
        }
    }
}
