import java.util.Scanner;

public class Ejercicio13 {
    public static String resultado(int suspensos){
        String resultado = "";
        if (suspensos > 0){
            resultado = "Está suspenso.";
        }else{
            resultado = "Esta aprobado.";
        }
        return resultado;
    }
    public static String nombre(int numero){
        String resultado = "";
        if (numero == 1){
            resultado = "Antonio";
        }else if (numero == 2){
            resultado = "Jaime";
        }else if (numero == 3){
            resultado = "Pedro";
        }else if (numero == 4){
            resultado = "Manuel";
        }else if (numero == 5){
            resultado = "Maite";
        }else{
            System.out.println("Numero incorrecto");
        }
        return resultado;
    }
    public static int obtenerSuspensos(int numero){
        int suspensos = 0;
        if (numero == 1){
            suspensos = 3;
        }else if (numero == 2){
            suspensos = 8;
        }else if (numero == 3){
            suspensos = 2;
        }else if (numero == 4){
            suspensos = 0;
        }else if (numero == 5){
            suspensos = 0;
        }
        return suspensos;
    }
    public static void main(String[] args){


        System.out.println("Dame un numero del 1 al 5");
        int numero = new Scanner(System.in).nextInt();

        System.out.println("El usuario " + nombre(numero) + " tiene " + obtenerSuspensos(numero) + " suspensos y está " + resultado(obtenerSuspensos(numero)));
    }
}
