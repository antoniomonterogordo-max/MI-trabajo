package antonio.prog.tema2.Ejercicio15complementoa;

import java.util.Scanner;

public class JuegoAdivinarSuma {
    public static int resultadoAdivinarSuma(int a, int b){
        return a+ b;
    }
    public static void main(String[] args){
        int a = 35;
        int b = 87;

        System.out.println("Dime el resultado de sumar 35 + 87: ");
        int resultadoSuma = new Scanner(System.in).nextInt();

        if (resultadoSuma == resultadoAdivinarSuma(a, b)){
            System.out.println("Has acertado");
        }else{
            System.out.println("No has acertado");
        }
    }
}
