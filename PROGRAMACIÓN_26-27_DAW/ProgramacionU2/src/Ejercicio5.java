import java.util.Scanner;

public class Ejercicio5 {
    public static String ciudad(int prefijo) {
        if (prefijo == 950) {
            return "Almería";
        } else if (prefijo == 951 || prefijo == 952) {
            return "Málaga";
        } else if (prefijo == 953) {
            return "Jaén";
        } else if (prefijo == 954 || prefijo == 955) {
            return "Sevilla";
        } else if (prefijo == 956) {
            return "Cádiz";
        } else if (prefijo == 957) {
            return "Córdoba";
        } else if (prefijo == 958) {
            return "Granada";
        } else if (prefijo == 959) {
            return "Huelva";
        } else {
            return "Prefijo desconocido";
        }
    }

    public static void main(String[] args) {
        System.out.println("Dime el prefijo de la ciudad:");
        System.out.println("Prefijos: Almería(950), Málaga(951 o 952), Jaén(953), Sevilla(954 o 955), Cádiz(956), Córdoba(957), Granada(958), Huelva(959)");

        int prefijo = new Scanner(System.in).nextInt();

        System.out.println("La ciudad es: " + ciudad(prefijo));
    }
}
