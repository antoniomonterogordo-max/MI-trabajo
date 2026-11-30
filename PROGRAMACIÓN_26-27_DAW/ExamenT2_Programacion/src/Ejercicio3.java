import java.util.Scanner;

public class Ejercicio3 {
    public static Boolean mismo(int año1, int año2){
        boolean salida = false;
        if (año1>0 && año2>0){
            if (año1/100+1 == año2/100+1){
                salida=true;
            }else {
                salida = true;
            }
        }else {
            System.out.println("Año no posible");
        }
        return salida;
    }
    public static int siglo(int año){
        int salida = 0;
        if (año>0){
            if (año<=100){
                salida=1;
            }else {
                salida = año/100+1;
            }
        }else {
            System.out.println("Año no posible");
        }
        return salida;
    }
    public static void main(String[] args){
        System.out.println("Dime un año: ");
        int año = new Scanner(System.in).nextInt();

        System.out.println("Es el siglo: " + siglo(año));

        System.out.println("Dime un año: ");
        int año1 = new Scanner(System.in).nextInt();
        System.out.println("Dime otro año: ");
        int año2 = new Scanner(System.in).nextInt();
        System.out.println("¿Son del mismo siglo? " + mismo(año1, año2));

        añosEspecificos();
    }
    public static void añosEspecificos(){
        System.out.println("Mostrare el sigloo dle año 1942, y si el 2000 y el 2027 estan en el mismo siglo ");
        int año1942 = 1942;
        int año2000 = 2000;
        int año2027 = 2027;
        System.out.println("Siglo de 1942: " + siglo(año1942));
        System.out.println("¿Mismo siglo? " + mismo(año2000, año2027));
    }
}
