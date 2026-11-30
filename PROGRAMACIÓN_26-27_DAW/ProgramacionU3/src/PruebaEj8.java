import bpc.daw.objetos.Caja;

public class PruebaEj8 {
    public static void main(String[] args){
        String primerMensaje = "Hola mundo";
        String segundoMensaje = "Adios mundo";
        Caja caja1 = new Caja(primerMensaje);
        Caja caja2 = new Caja(segundoMensaje);
        caja1.abrirCaja();
        caja2.abrirCaja();
        System.out.println(caja1.getMensaje());
        System.out.println(caja2.getMensaje());

        System.out.println("Cambio los mensajes");
        caja1.cambiarMensaje(segundoMensaje);
        caja2.cambiarMensaje(primerMensaje);
        System.out.println(caja1.getMensaje());
        System.out.println(caja2.getMensaje());

    }
}
