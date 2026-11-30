import bpc.daw.objetos.TarjetaCredito;



public class Ejercicio29 {
    public static boolean vaciarTarjeta(TarjetaCredito tarjeta, int contraseña) {
        try {
            int saldoActual = tarjeta.getSaldo(contraseña);
            if (saldoActual > 0) {
                return tarjeta.sacarDinero(saldoActual, contraseña);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        TarjetaCredito miTarjeta = new TarjetaCredito(500, 1234);

        boolean resultado1 = vaciarTarjeta(miTarjeta, 9999);
        System.out.println("¿Operación exitosa? " + resultado1);

        boolean resultado2 = vaciarTarjeta(miTarjeta, 1234);
        System.out.println("¿Operación exitosa? " + resultado2);

        try {
            System.out.println("Saldo actual en la tarjeta: " + miTarjeta.getSaldo(1234));
        } catch (Exception e) {
            System.out.println("Error al consultar saldo.");
        }
    }
}
