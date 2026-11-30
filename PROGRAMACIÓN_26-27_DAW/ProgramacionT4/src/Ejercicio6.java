import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args){
        int cazados = 0;
        int piezas = 30;
        System.out.println("¿Cuantas piezas se pueden cazar hoy? " + piezas);
        System.out.println("Empezamos la caza");
        while(cazados<piezas){
            System.out.println("Introduzca el numero de cazados");
            int nuevos = new Scanner(System.in).nextInt();
            cazados = cazados + nuevos;

            if (cazados>piezas){
                System.out.println("Numero excedido de piezas");
            } else if (cazados==piezas){
                System.out.println("Has llegado al cupo");
            } else {
                System.out.println("Lleva cazados " + cazados + " de " +piezas+ " piezas");
            }
        }
        System.out.println("Pulsa una tecla para finalizar");
        new Scanner(System.in).nextLine();
    }
}
