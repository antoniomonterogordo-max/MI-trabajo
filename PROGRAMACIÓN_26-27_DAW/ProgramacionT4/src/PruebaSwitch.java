import java.util.Scanner;

public class PruebaSwitch {
    public static void opcionSuma(int num1, int num2){
    }
    public static void main(String[] args){
        System.out.println("Elige un número");
        int num1 = new Scanner(System.in).nextInt();
        System.out.println("Elige otro número");
        int num2= new Scanner(System.in).nextInt();

        String opcion = new Scanner(System.in).nextLine();
        char operacion = opcion.charAt(0);
        switch (operacion){
            case 's', 'S'-> opcionSuma(num1, num2);
        }
    }
}
