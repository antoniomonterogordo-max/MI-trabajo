public class Practica3 {

    public static double f(double x) {
        return 3 * Math.pow(x / 2.0, 3) / (x * x - x + 3);
    }

    public static double g(double x) {
        return (x / 5.0) - (1.0 / (x * x - x + 3));
    }

    public static double h(double x, double y) {
        return g(y * y) + (x * x - x + 3) * ((4 * x) / (6 - y));
    }

    public static double resultado(int opcion, double x, double y) {
        if (opcion == 1) {
            return f(x);
        } else if (opcion == 2) {
            return g(x);
        } else if (opcion == 3) {
            return h(x, y);
        } else {
            System.out.println("Opción no correcta");
            return 0;
        }
    }

    public static void main(String[] args) {

        System.out.println("f(0) = " + f(0));
        System.out.println("f(1) = " + f(1));
        System.out.println("f(-2) = " + f(-2));

        System.out.println("g(3) = " + g(3));
        System.out.println("g(6) = " + g(6));

        System.out.println("h(0.1, 0) = " + h(0.1, 0));
        System.out.println("h(0, 1) = " + h(0, 1));
        System.out.println("h(-3.2, 0) = " + h(-3.2, 0));
        System.out.println("h(-3, 2) = " + h(-3, 2));
    }
}