import java.util.Scanner;

public class PruebaEj15 {
    public static void main(String[] args){
        String clave = "hola";
        System.out.println("Pon la contraseña: ");
        String introducido = new Scanner(System.in).nextLine();
        if (introducido.equals(clave)){
            System.out.println("Clave correcta");
        }else {
            System.out.println("Clave no correcta");
        }
    }
}
