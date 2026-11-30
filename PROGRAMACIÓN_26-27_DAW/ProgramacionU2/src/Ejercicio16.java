import java.util.Scanner;

public class Ejercicio16 {
    public static String resultado(boolean palabra){
        String conclusion = "";
        if (palabra == true){
            conclusion = "Si";
        }else {
            conclusion = "No";
        }
        return conclusion;
    }
    public static void main(String[] args){
        System.out.println("Ponme true o false");
        boolean palabra = new Scanner(System.in).nextBoolean();

        System.out.println("Ha salido que " + resultado(palabra));
    }
}
