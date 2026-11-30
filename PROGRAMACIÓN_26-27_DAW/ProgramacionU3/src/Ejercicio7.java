import bpc.daw.objetos.Caja;

public class Ejercicio7 {
    public static void main(String[] args){
        Caja c1 = new Caja("Estas empanao");
        c1.abrirCaja();
        String mensaje = c1.getMensaje();
        System.out.println(mensaje);
        c1.cambiarMensaje("Ahora si");
        String mensaje1 = c1.getMensaje();
        System.out.println(mensaje1);
    }
}
