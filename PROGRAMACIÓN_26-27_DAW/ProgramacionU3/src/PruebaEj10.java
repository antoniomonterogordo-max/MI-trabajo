import bpc.daw.mario.Mario;

public class PruebaEj10 {
    public static void main(String[] args){
        Mario m1 = new Mario(472, 113);
        Mario m2 = new Mario(482, 103);
        double distancia1 = m1.getDistanciaOrigen();
        double distancia2 = m2.getDistanciaOrigen();
        if (distancia1 > distancia2){
            System.out.println("El mario 1 esta mas cerca del origen: " + distancia1);
        } else if (distancia2 > distancia1) {
            System.out.println("El mario 2 esta mas cerca del origen: " + distancia2);
        }else {
            System.out.println("Estan a la misma distancia");
        }
    }
}
