import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args){

        System.out.println("¿Cuál es tu correo?");
        String correo = new Scanner(System.in).nextLine();

        int posicionArroba = correo.indexOf("@");
        if (posicionArroba != -1) {
            String usuario = correo.substring(0, posicionArroba);

            String dominio = correo.substring(posicionArroba + 1);

            System.out.println("Tu nombre de usuario es: " + usuario);
            System.out.println("Tu dominio es: " + dominio);
        } else {
            System.out.println("El correo introducido no es válido.");
        }
    }
}
