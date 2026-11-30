import java.util.Scanner;

public class PruebaEj17 {
    public static void main(String[] args){
        System.out.println("¿Cual es el nombre de tu usuario?: ");
        String nombre = new Scanner(System.in).nextLine();
        System.out.println("¿Cual es tu dominio?: ");
        String dominio = new Scanner(System.in).nextLine();

        if (dominio.endsWith(".com")||dominio.endsWith(".es")){
            System.out.println("Tu correo es: " + nombre + dominio);
        }else {
            System.out.println("Dominio no correcto");
        }
    }
}
