import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args){
        String palabra = "";
        while(palabra!="si"&& palabra!="no"){
            System.out.println("¿Eres mayor de edad?(si/no): ");
            palabra = new Scanner(System.in).nextLine();
            if (palabra.equalsIgnoreCase("si")){
                System.out.println("El usuario es mayor de edad");
                palabra = "si";
            }else if(palabra.equalsIgnoreCase("no")){
                System.out.println("El usuario es menor de edad");
                palabra = "no";
            }else {
                System.out.println("No te entiendo");
            }
        }
    }
}
