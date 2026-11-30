import java.util.Scanner;

public class Ejercicio2 {
    public static String bisiesto(int año){
        String resultado = "";
        if (año%400 == 0){
            resultado = "Es bisiesto";
        }else if (año%400 != 0 && año % 4 == 0 && año %100 != 0){
            resultado = "Es bisiesto";
        }else {
            resultado = "No lo es";
        }
        return resultado;
    }
    public static void main(String[] args){
        System.out.println("Dime un año: ");
        int año = new Scanner(System.in).nextInt();

        System.out.println("¿Es bisiesto?: " + bisiesto(año));
    }
}
