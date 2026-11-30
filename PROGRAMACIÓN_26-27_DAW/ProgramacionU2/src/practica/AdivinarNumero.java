package practica;

import java.util.Scanner;

public class AdivinarNumero {
    public static void jugar(){
            System.out.println("Dame un número. ");
            int numero1 = new Scanner(System.in).nextInt();
            boolean resultado = numero1 == 53;
            if (resultado){
                System.out.println("Has acertado");
            }else {
                System.out.println("Has fallado");
            }
    }
}
