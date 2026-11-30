import bpc.daw.mario.Cañon;
import bpc.daw.mario.Disparo;

public class Ejercicio3 {
    public static void main(String[] args){
        Cañon c1 = new Cañon(500,500);
        Cañon c2 = new Cañon(500,600);
        c1.disparar(300, 233);
        c1.disparar(568, 967);
        c1.disparar(879, 193);
        c2.disparar(402, 704);
        c2.disparar(671, 322);
        System.out.println("EL priemro ha disparado 3 veces");
        System.out.println("El segundo ha disparado 2 veces");
    }
}
