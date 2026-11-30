import java.util.Scanner;

public class Ejercicio6 {
    public static double resultado(String operacion, int numero){
        if (operacion == "cuadrado"){
            return numero*numero;
        }else if (operacion == "obtenerPi"){
            return 3.14159;
        }else if (operacion == "diametroCircunferencia"){
            if (numero >= 0) {
                return 2*numero;
            }else {
                System.out.println("El número tiene que ser mayor o igual a 0");
                return -1;
            }
        }else if (operacion == "longitudCircunferencia"){
            if (numero >= 0) {
                return 2*3.14159*numero;
            }else {
                System.out.println("El número tiene que ser mayor o igual a 0");
                return -1;
            }
        }else if (operacion == "areaCirculo"){
            if (numero >= 0) {
                return 3.14159*(numero*numero);
            }else {
                System.out.println("El número tiene que ser mayor o igual a 0");
                return -1;
            }
        }else {
            System.out.println("Operación no válida");
            return -1;
        }
    }
    public static void main(String[] args){
        System.out.println("diem que operación quieres: cuadrado, obtenerPi, diametroCircunferencia, longitudCircunferencia, areaCirculo");
        System.out.println("Ponlo igual que pone arriba");
        String operacion = new Scanner(System.in).nextLine().intern();
        System.out.println("Dame un número entero: ");
        int numero = new Scanner(System.in).nextInt();

        System.out.println("El resultado y operacion es: " + resultado(operacion, numero));
    }
}
