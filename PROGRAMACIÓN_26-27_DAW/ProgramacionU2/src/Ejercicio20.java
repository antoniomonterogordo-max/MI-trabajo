import java.util.Scanner;

public class Ejercicio20 {
    public static double preguntasT(int acertadas){
        return acertadas*(4.0/8.0);
    }
    public static double preguntasP(int acertadas){
        return acertadas*(6.0/8.0);
    }
    public static double notaFinal(double notaT,double notaP){
        return notaT+notaP;
    }

    public static void main(String[] args) {
        System.out.println("Introduce: ¿cuántas preguntas de teoría tienes bien?");
        int preguntasT=new Scanner(System.in).nextInt();
        System.out.println("Introduce: ¿cuántas preguntas de problemas tienes bien?");
        int preguntasP=new Scanner(System.in).nextInt();

        System.out.println("Nota teoría: " + preguntasT(preguntasT));
        System.out.println("Nota problemas: " + preguntasP(preguntasP));
        System.out.println("Nota final: " + notaFinal(preguntasT,preguntasP));
    }
}
