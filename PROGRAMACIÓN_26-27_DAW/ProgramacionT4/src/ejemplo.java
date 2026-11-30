import java.util.Scanner;

public class ejemplo {
    public static void main(String[] args){
        boolean repetir = true;
        while(repetir){
            System.out.println("Pon un número: ");
            int salida = new Scanner(System.in).nextInt();
            if (salida==1){
                repetir = false;
            }
        }
    }
}
