import bpc.daw.objetos.Caja;

public class Ejercicio6 {
    public static void main(String[] args){
        Caja c1 = new Caja("Bienvenidos al instituto");
        String mensaje = c1.getMensaje();
        System.out.println(mensaje);
        c1.abrirCaja();
        String mensaje2 = c1.getMensaje();
        System.out.println(mensaje2);
    }
}
