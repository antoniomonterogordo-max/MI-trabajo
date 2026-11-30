import java.util.Scanner;

public class Ejercicio14 {
    public static int precioDia(int numero){
        int precio = 0;
        if (numero >= 0 && numero <= 5){
            precio = 10;
        }else if (numero > 5 && numero <= 7) {
            precio = 15;
        }else{
            System.out.println("Numero incorrecto");
        }
        return precio;
    }
    public static int descuentoEdad(int edad){
        return (edad >= 0 && edad <= 3)? 100 :
                (edad <= 6)? 60 :
                        (edad <= 10)? 40 :
                                (edad <= 12)? 30 : 0;
    }
    public static int descuentoPase(int pase){
        int resultado = 0;
        if (pase == 1){
            resultado = 5;
        }else {
            resultado = 0;
        }
        return resultado;
    }
    public static void main(String[] args){
        System.out.println("¿Qué día es hoy?(1-7): ");
        int numero = new Scanner(System.in).nextInt();
        System.out.println("¿Qué edad tienes?: ");
        int edad = new Scanner(System.in).nextInt();
        System.out.println("¿Tienes el VIP?(1 = si, 2 = no): ");
        int VIP = new Scanner(System.in).nextInt();

        double precioBase = precioDia(numero);

        if (precioBase > 0) {
            double descEdad = descuentoEdad(edad);
            double descVIP = descuentoPase(VIP);

            double precioConDescEdad = precioBase - (precioBase * (descEdad / 100.0));

            double precioFinal = precioConDescEdad - (precioConDescEdad * (descVIP / 100.0));

            System.out.println("El coste final de la entrada es: " + precioFinal + " euros");
        } else {
            System.out.println("No se puede calcular el precio debido a un día incorrecto.");
        }
    }
}
