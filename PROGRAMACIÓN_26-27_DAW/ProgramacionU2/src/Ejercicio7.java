import java.util.Scanner;

public class Ejercicio7 {
    public static double resultado (char primeraLetra, char segundaLetra, char terceraLetra, char cuartaLetra, char quintaLetra){
        return (int)primeraLetra + segundaLetra + terceraLetra + cuartaLetra + quintaLetra;
    }
    public static void main(String[] args){
        char primeraLetra = 'A';
        char segundaLetra = 'd';
        char terceraLetra = 'i';
        char cuartaLetra = 'o';
        char quintaLetra = 's';
        System.out.println("Voy a dar la suma de la palabra Adios");

        System.out.println("El resultado de sumar los valores Unicode es: " + resultado(primeraLetra, segundaLetra, terceraLetra, cuartaLetra, quintaLetra));
    }
}
