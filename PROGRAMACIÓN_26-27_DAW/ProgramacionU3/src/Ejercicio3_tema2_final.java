import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ejercicio3_tema2_final {
    public static void main(String[] args){
        Consola c1 = new Consola();
        Teclado teclado = c1.getTeclado();
        teclado.setTipoCursor(0);


        try {
            BufferedImage bf = ImageIO.read(new File("fondo.jpg"));
            FondoImagen fi1 = new FondoImagen(bf);
            fi1.setEscalado(true);
            c1.getCapaFondo().setFondo(fi1);

            teclado.leerCaracter();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        teclado.leerCaracter();
    }
}
