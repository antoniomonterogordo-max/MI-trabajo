import java.util.Scanner;

public class Ejercicio9 {
    public static void aprovado(double nota){
        if (nota >= 5){
            System.out.println("Esta aprovado");
        }else{
            System.out.println("No esta aprovado");
        }
    }
    public static String resultado(double nota){
        if (nota < 5){
            return "Estas suspenso";
        }else if (nota >= 5 && nota < 6){
            return "Tienes un bien";
        }else if (nota >= 6 && nota < 7){
            return "Tienes un suficiente";
        }else if (nota >= 7 && nota < 9){
            return "Tienes un notable";
        }else if (nota >= 9 && nota < 10){
            return "Tienes un sobresaliente";
        }else if (nota == 10){
            return "Tienes matrícula";
        }else{
            return "Número no correcto";
        }
    }
    public static void main(String[] args){
        System.out.println("¿Qué nota tienes?: ");
        double nota = new Scanner(System.in).nextDouble();

        System.out.println("Tiene una nota de " + nota + " y estas " + resultado(nota));
        aprovado(nota);
    }
}
