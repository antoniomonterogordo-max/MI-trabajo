import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Ejercicio8_tema2_final {
    public static void main(String[] args){
        Consola consola = new Consola();
        CapaTexto texto = consola.getCapaTexto();;
        Teclado teclado = consola.getTeclado();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics graphics = canvas.getGraphics();
        File archivo1 = new File("fondo.jpg");
        try {
            File archivo2 = new File("horrendo.pdf");

            BufferedImage bf1 = ImageIO.read(archivo1);
            BufferedImage bf2 = ImageIO.read(archivo2);
            graphics.drawImage(bf1, 0, 50, null);
            graphics.drawImage(bf2, 0, 50, null);

            texto.cls();
            canvas.cls();
            texto.printct(0, "Pulsa una tecla para salir");
            graphics.drawImage(bf1, 0, 50, null);
            graphics.drawImage(bf2, 0, 50, null);
            teclado.leerCaracter();


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        teclado.leerCaracter();
    }
}
