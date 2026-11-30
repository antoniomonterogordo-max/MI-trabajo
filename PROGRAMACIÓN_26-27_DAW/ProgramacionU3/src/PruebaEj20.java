import java.io.File;
import java.util.Scanner;

public class PruebaEj20 {
    public static void main(String[] args){
        System.out.println("Dime la dirección del archivo: ");
        String ruta = new Scanner(System.in).nextLine();
        File file = new File(ruta);
        if (file.exists()){
            System.out.println("El archivo exite");
        }else {
            System.out.println("El archivo no existe");
        }
    }
}
