import bpc.daw.mario.Cañon;
import bpc.daw.mario.Disparo;
import bpc.daw.mario.Mario;

public class Ejercicio11 {
    public static void main(String[] args){
        Mario m1 = new Mario(800, 137);
        Cañon c1 = new Cañon(132, 351);
        Disparo d1 = new Disparo(c1.getX(), c1.getY(), m1.getX(), m1.getY());
    }
}
