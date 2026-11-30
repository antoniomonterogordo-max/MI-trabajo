import bpc.daw.objetos.TarjetaCredito;

public class PruebaEj26 {
    public static void main(String[] args){
        int contraseña = 2222;
        int saldo = 1000;
        TarjetaCredito tarjetaCredito = new TarjetaCredito(saldo, contraseña);
        try {
            tarjetaCredito.ingresarDinero(100);
            System.out.println("Ingreso 100 euros");
            int tarjeta = tarjetaCredito.getSaldo(contraseña);
            System.out.println("Dinero de la cuenta: " + tarjeta);
            System.out.println("Quito 2800 euros.");
            boolean retirado = tarjetaCredito.sacarDinero(2800,contraseña);
            if(retirado){
                System.out.println("Saldo después de retirar 2800: " + tarjetaCredito.getSaldo(contraseña));
            }else{
                System.out.println("No se ha podido retirar la cantidad. Cantidad incorrecta");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
