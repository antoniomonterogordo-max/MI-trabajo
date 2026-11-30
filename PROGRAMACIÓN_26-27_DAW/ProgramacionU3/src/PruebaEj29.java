import bpc.daw.objetos.TarjetaCredito;

public class PruebaEj29 {
    public static boolean vaciarTarjeta(TarjetaCredito tarjetaCredito, int contraseña){
        try {
            int dinero = tarjetaCredito.getSaldo(contraseña);
            if (dinero>0){
                System.out.println("El dinero se ha quedado a cero");
                return  tarjetaCredito.sacarDinero(dinero, contraseña);
            }
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public static void main(String[] args){
        int saldo = 1000;
        int contraseña = 0000;
        TarjetaCredito tarjetaCredito = new TarjetaCredito(saldo, contraseña);

        System.out.println(vaciarTarjeta(tarjetaCredito, contraseña));
    }
}
