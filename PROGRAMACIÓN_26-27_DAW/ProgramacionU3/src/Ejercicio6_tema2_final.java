import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Ejercicio6_tema2_final {
    public static void main(String[] args){
        Consola consola = new Consola();
        CapaTexto texto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        File archivo = new File("horrendo.pdf");
        try {
            Font fuente = Font.createFont(Font.TRUETYPE_FONT,archivo);
            texto.setFont(fuente);
            texto.setTamTexto(50);
            texto.println("texto escrito en la nueva fuente");
            teclado.leerCaracter();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (FontFormatException e) {
            System.out.println(e.getMessage());
        }


    }
}
