import java.util.Scanner;
public class Ejercicio3 {
    public static double resultado(double primer, double segundo, double tercer, double cuarto){
        return (primer + segundo + tercer + cuarto) / 4;
    }


    public static void main(String[] args){

        System.out.println("Dame un primer número: ");
        double primer = new  Scanner(System.in).nextDouble();
        System.out.println("Dame un segundo número: ");
        double segundo = new  Scanner(System.in).nextDouble();
        System.out.println("Dame un tercer número: ");
        double tercer = new  Scanner(System.in).nextDouble();
        System.out.println("Dame un cuarto número: ");
        double cuarto = new  Scanner(System.in).nextDouble();

        double salida = resultado(primer, segundo, tercer, cuarto);
        System.out.println("El resultado de sumar y dividir todos los numeros entre 4 es: " + salida);

    }
}

