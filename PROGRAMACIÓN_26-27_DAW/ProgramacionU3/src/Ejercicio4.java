import bpc.daw.objetos.DepositoAgua;

public class Ejercicio4 {
    public static void main(String[] args){
        DepositoAgua d1 = new DepositoAgua(15, 50);
        d1.dibujar();
         double porcentaje = d1.getCantidadActual() * 100 / d1.getCapacidadMaxima();
        System.out.println("La cantidad es de " + porcentaje + " %");
    }
}
