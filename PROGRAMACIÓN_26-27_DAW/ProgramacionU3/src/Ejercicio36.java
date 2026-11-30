import java.util.Scanner;

public class Ejercicio36 {
    public static void main(String[] args){
        System.out.println("Ponme un número en decimal para pasarlo a binario y hexadecimal: ");
        int num = new Scanner(System.in).nextInt();

        String salidaBinario = Integer.toBinaryString(num);
        String salidaHexadecimal = Integer.toHexString(num);
        System.out.println(salidaBinario);
        System.out.println(salidaHexadecimal);
    }
}
