import bpc.daw.objetos.DepositoAgua;

public class Ejercicio12 {
    public static void main(String[] args){
        DepositoAgua d1 = new DepositoAgua(0, 100);
        System.out.println("La cantidad actual es de: " + d1.getCantidadActual() + " de " + d1.getCapacidadMaxima() + " litros totales");
        boolean vacio = d1.getCantidadActual() == 0;
        if (vacio){
            System.out.println("¿Esta vacio?: " + vacio);
        }else{
            System.out.println("¿Esta vacio?: " + vacio);
        }

    }
}
