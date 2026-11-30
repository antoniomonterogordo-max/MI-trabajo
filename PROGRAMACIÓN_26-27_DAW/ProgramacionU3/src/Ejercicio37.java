public class Ejercicio37 {
    public static void main(String[] args){
        int primer = 1;
        int segundo = -5;
        int tercero = 6;
        System.out.println("Se van a hacaer los dos resultados de x^2-5x+6");
        double dentro = Math.pow(segundo, 2)-4*primer*tercero;
        double salida1 = (-segundo+Math.sqrt(dentro))/(2*primer);
        double salida2 = (-segundo-Math.sqrt(dentro))/(2*primer);

        System.out.println("Positivo da: " + salida1);
        System.out.println("Negativo da: " + salida2);
    }
}
