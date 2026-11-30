import bpc.daw.objetos.DepositoAgua;

import java.util.Random;

public class Ejercicio5 {
    public static void main(String[] args){
        Random r = new Random();
        int cantidadMaxima = 100;
        int cantidadInicial = r.nextInt(0,101);
        DepositoAgua depositoAgua = new DepositoAgua(cantidadInicial,cantidadMaxima);
        while (depositoAgua.getCantidadActual()!=cantidadMaxima){
            System.out.println("Tienes: " + depositoAgua.getCantidadActual());
            depositoAgua.añadirLitro();
        }
        System.out.println("Cantidad máxima");
    }
}
