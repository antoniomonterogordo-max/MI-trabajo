import java.util.Scanner;

public class Ejercicio12 {
    public static double noreduccion(int cantidad, double precio){
        return (cantidad*precio);
    }
    public static double ahorro(double a, double b){
        double resultado = 0;
        if (a < b){
            resultado = b - a;
        }else{
            resultado = a - b;
        }
        return resultado;
    }
    public static double reduccion(int cantidad, double precio){
        double operacion = ((100 - 2.5) / 100);
        return (cantidad*precio)*operacion;
    }
    public static void main(String[] args){
        final int cantidad1 = 30;
        final double precio1 = 1.932;
        final int cantidad2 = 26;
        final double precio2 = 1.821;
        final int cantidad3 = 43;
        final double precio3 = 1.949;
        final int cantidad4 = 38;
        final double precio4 = 1.969;

        System.out.println("Repostaje, litros: " + cantidad1 + ". precio/l " + precio1);
        System.out.println("Repostaje, litros: " + cantidad2 + ". precio/l " + precio2);
        System.out.println("Repostaje, litros: " + cantidad3 + ". precio/l " + precio3);
        System.out.println("Repostaje, litros: " + cantidad4 + ". precio/l " + precio4);

        double reduccion1 = reduccion(cantidad1, precio1);
        double reduccion2 = reduccion(cantidad2, precio2);
        double reduccion3 = reduccion(cantidad3, precio3);
        double reduccion4 = reduccion(cantidad4, precio4);
        double total = (reduccion1 + reduccion2 + reduccion3 + reduccion4);
        System.out.println("Se ha gastado " + total + " euros este mes.");

        double noreduccion1 = noreduccion(cantidad1, precio1);
        double noreduccion2 = noreduccion(cantidad2, precio2);
        double noreduccion3 = noreduccion(cantidad3, precio3);
        double noreduccion4 = noreduccion(cantidad4, precio4);
        double sinReduccion = (noreduccion1 + noreduccion2 + noreduccion3 + noreduccion4);
        System.out.println("Sin la reduccion se habria gastado " + sinReduccion + " euros.");

        double ahorrado1 = ahorro(reduccion1, noreduccion1);
        double ahorrado2 = ahorro(reduccion2, noreduccion2);
        double ahorrado3 = ahorro(reduccion3, noreduccion3);
        double ahorrado4 = ahorro(reduccion4, noreduccion4);
        double ahorradoTotal = (ahorrado1 + ahorrado2 + ahorrado3 + ahorrado4);
        System.out.println("Con la tarjeta se ha ahorrado " + ahorradoTotal + " euros.");

    }
}
