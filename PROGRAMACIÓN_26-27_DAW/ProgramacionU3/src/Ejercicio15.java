import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args){
        String clave = "Cyber";
        System.out.println("Intenta adivinar la clave");
        String resultado = new Scanner(System.in).nextLine();
        boolean salida = clave.equals(resultado);
        if (salida){
            System.out.println("Has acertado");
        }else{
            System.out.println("No has acertado");
        }
    }
}
