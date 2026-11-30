import java.util.Scanner;

public class Practica5 {
    public static String litrosNecesarios(int km, int cons, int capac){
        double capDistancia = capac*100/cons;
        return (capDistancia>=km)? "Puedes hacer el viaje": "No puedes";
    }
    public static void main(String[] args){
        System.out.println("Distancia del viaje en km: ");
        int distancia = new Scanner(System.in).nextInt();
        System.out.println("Consumo del coche cada 100km: ");
        int consumo = new Scanner(System.in).nextInt();
        System.out.println("Capacidad del deposito");
        int capacidad = new Scanner(System.in).nextInt();

        System.out.println("Puedes hacer el viaje: " +litrosNecesarios(distancia, consumo, capacidad) );
    }
}
