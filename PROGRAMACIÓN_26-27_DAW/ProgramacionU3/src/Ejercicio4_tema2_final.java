import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Ejercicio4_tema2_final {
    public static void main(String[] args){
        Consola c1 = new Consola();
        CapaTexto cap1 = c1.getCapaTexto();
        cap1.setColorTexto(Color.YELLOW);
        Teclado teclado = c1.getTeclado();
        teclado.setTipoCursor(teclado.CURSOR_NULO);
        cap1.println("Introduce la ruta de la imagen");
        String ruta = teclado.leerCadenaCaracteres();

        try {
            File archivo = new File(ruta);
            BufferedImage bf = ImageIO.read(archivo);
            FondoImagen fondo = new FondoImagen(bf);
            fondo.setEscalado(true);
            CapaFondo cp = c1.getCapaFondo();
            cp.setFondo(fondo);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        teclado.leerCaracter();
    }
}
