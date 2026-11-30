import bpc.daw.mario.Mario;

public class Practica2 {
    public static void main(String[] args){
        Mario m1 = new Mario(500);
        m1.pensar();
        System.out.println("Coordenadas de Mario: (" + m1.getX() + " , " + m1.getY() + ")");
        double distancia = m1.getDistanciaOrigen();
    }

}
