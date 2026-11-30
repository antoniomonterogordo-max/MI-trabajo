import bpc.daw.mario.Mario;

public class Ejercicio10 {
    public static void main(String[] args){
        Mario m1 = new Mario(800, 137);
        Mario m2 = new Mario(450, 167);

        m2.getDistanciaOrigen();
        System.out.println();
        if (m2.getDistanciaOrigen() < m1.getDistanciaOrigen()){
            System.out.println("El mario 2 esta mas cerca del origen");
        } else if (m2.getDistanciaOrigen() > m1.getDistanciaOrigen()) {
            System.out.println("El mario 1 esta mas cerca del origen");
        }else {
            System.out.println("Están a la misma distancia");
        }
    }
}
