import java.util.Scanner;
public class Ejercicio25 {
    public static double posibleUsoCombustible(int cons, int dist) {
        return (cons / 100.0) * dist;
    }

    public static double usoCombustible(int cap, int cons) {
        return (cap / cons) * 100.0;
    }

    public static String viaje(double uso, double viaje) {
        return (uso >= viaje) ? "Puedes realizar el viaje" : "No puedes realizarlo";
    }
    public static void main(String[] args){
        System.out.println("Cuantos kilometros son de viaje: ");
        int kilometros = new Scanner(System.in).nextInt();
        System.out.println("Cuanto consume el coche(l/100km): ");
        int consumo = new Scanner(System.in).nextInt();
        System.out.println("Cual es la capacidad del coche: ");
        int capacidad = new Scanner(System.in).nextInt();

        double calculoUso = usoCombustible(capacidad, consumo);
        double posibleUso = posibleUsoCombustible(consumo, kilometros);

        System.out.println("Tu coche podrá recorrer: " + calculoUso + " kilometros.");
        System.out.println("Se necesitan " + posibleUso + " litros para el viaje.");
        System.out.println("¿Puedes realizar el viaje? " + viaje(calculoUso, kilometros));
    }
}
