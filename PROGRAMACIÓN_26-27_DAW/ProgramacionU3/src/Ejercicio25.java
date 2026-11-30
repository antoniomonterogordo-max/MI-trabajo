import bpc.daw.objetos.TarjetaCredito;

import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args){

        try {
            TarjetaCredito t1 = new TarjetaCredito(5000, 1111);

            System.out.println("Saldo inicial de la cuenta: " + t1.getSaldo(1111) + " €");

            System.out.println("Introduce la contraseña (1111) para sacar dinero:");
            int contraseña = new Scanner(System.in).nextInt();

            t1.sacarDinero(2000, contraseña);
            System.out.println("Se han retirado 2000 € correctamente.");

            System.out.println("Saldo actual de la cuenta: " + t1.getSaldo(contraseña) + " €");

        }catch (Exception e) {
            System.out.println("Se ha producido un error: " + e.getMessage());
        }
    }
}
