import java.awt.Color;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

public class Ejercicio1_tema2_final {
    public static void main(String[] args){
        Consola c1 = new Consola();
        String texto = "Bienvenidos al instituto";
        CapaTexto capa1 = c1.getCapaTexto();
        capa1.setColorTexto(Color.RED);

        capa1.printct(12, texto);
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println("No se ha podido");
        }
    }

}
