import java.util.Random;
import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        System.out.println("¿Cuantas veces quieres tirar el dado?");
        int numero = new Scanner(System.in).nextInt();
        Random random = new Random();
        int numero1 = 0;
        int numero2 = 0;
        int numero3 = 0;
        int numero4 = 0;
        int numero5 = 0;
        int numero6 = 0;


        for (int i = 0; i < numero+1; i++) {
            int dado = random.nextInt(1, 7);
            if (dado == 1){
                numero1++;
            }else if (dado == 2){
                numero2++;
            }else if (dado == 3){
                numero3++;
            }else if (dado == 4){
                numero4++;
            }else if (dado == 5){
                numero5++;
            }else {
                numero6++;
            }
        }
        System.out.println("El primero ha salido: " + numero1);
        System.out.println("El segundo ha salido: " + numero2);
        System.out.println("El tercero ha salido: " + numero3);
        System.out.println("El cuarto ha salido: " + numero4);
        System.out.println("El quinto ha salido: " + numero5);
        System.out.println("El sexto ha salido: " + numero6);

    }
}
