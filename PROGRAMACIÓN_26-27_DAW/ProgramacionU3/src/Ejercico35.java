import java.util.Scanner;

public class Ejercico35 {
    public static void main(String[] args){
        System.out.println("Dime la cantidad de milisegundos que quieres hacer la pausa: ");
        long timepo = new Scanner(System.in).nextLong();
        try {
            Thread.sleep(timepo);
            System.out.println("El programa ha finalizado después de la pausa");
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());        }
    }
}
