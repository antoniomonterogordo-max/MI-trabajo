package practica;

import java.util.Scanner;

public class SumarNumero {
    public static int suma(int a, int b){
        return a+b;
    }
    public static void jugar(){
        int numeroSecreto = 35+87;
        System.out.println("¿Cuanto es la suma de 35 + 87?:");
        System.out.println("Dame un número. ");
        int numero1 = new Scanner(System.in).nextInt();
        System.out.println("Dame otro número. ");
        int numero2 = new Scanner(System.in).nextInt();

        boolean resultado = suma(numero1, numero2)==numeroSecreto;
        if (resultado){
            System.out.println(resultado);
        }else {
            System.out.println(resultado);
        }
    }
}
