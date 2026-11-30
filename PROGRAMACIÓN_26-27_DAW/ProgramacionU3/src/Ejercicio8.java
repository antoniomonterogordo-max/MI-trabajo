import bpc.daw.objetos.Caja;

public class Ejercicio8 {
    public static void main(String[] args){
        Caja c1 = new Caja("Hola Mundo");
        Caja c2 = new Caja("Adios Mundo");
        c1.abrirCaja();
        c2.abrirCaja();

        System.out.println("Mensaje de la primera caja: " + c1.getMensaje());
        System.out.println("Mensaje de la segunda caja: " + c2.getMensaje());

        String cambio = c1.getMensaje();
        c1.cambiarMensaje(c2.getMensaje());
        c2.cambiarMensaje(cambio);

        System.out.println("Mensaje de la primera caja tras el cambio: " + c1.getMensaje());
        System.out.println("Mensaje de la segunda caja tras el cambio: " + c2.getMensaje());
    }
}
