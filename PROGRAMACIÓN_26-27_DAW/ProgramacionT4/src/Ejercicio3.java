import java.util.Random;

public class Ejercicio3 {
    public static void main(String[] args){
        int numero = 0;
        while(numero!=10){
            Random r = new Random();
            int salida = r.nextInt(0,11);
            System.out.println("Número aleatorio entre 0 y 10 con la clase Random: " + salida);
            if (salida ==10){
                numero = 10;
            }else {
                System.out.println("Sigue");
            }


        }
    }
}
