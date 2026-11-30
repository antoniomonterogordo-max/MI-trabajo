import bpc.daw.objetos.TarjetaCredito;

import java.util.Scanner;

public class Ejercicio26 {
    public static void main(String[] args){
        try {
            TarjetaCredito t1 = new TarjetaCredito(1000, 2222);
            System.out.println("Saldo inicial de la cuenta: " + t1.getSaldo(1111) + " €");

            t1.ingresarDinero(100);
            System.out.println("Se han ingresado 100 euros");

            System.out.println("El saldo de la cuenta es de ");
        }catch (Exception e){
            System.out.println("Se ha producido un error: " + e.getMessage());
        }
    }
}
