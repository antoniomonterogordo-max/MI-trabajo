import java.util.Scanner;

public class PruebaEj18 {
    public static void main(String[] args){
        System.out.println("Pon tu dirección de correo");
        String salida = new Scanner(System.in).nextLine();

        int posArroba = salida.indexOf("@");
        if (posArroba == 1){
            System.out.println("El correo no es válido");
        }else{
            String usuario = salida.substring(0, posArroba);
            String dominio = salida.substring(posArroba);

            System.out.println("Tu nombre de usuario es: " + usuario);
            System.out.println("Tu dominio es: " + dominio);
        }
    }
}
