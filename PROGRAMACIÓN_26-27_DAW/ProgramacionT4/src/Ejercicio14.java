import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.Random;

public class Ejercicio14 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        Teclado teclado = consola.getTeclado();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics graphics = canvas.getGraphics();
        Random r = new Random();

        for (int i=0;i<9;i++){
            int ancho = r.nextInt();
            int alto = r.nextInt();
            int posicionx = r.nextInt(0,100);
            int posiciony = r.nextInt(0,100);

            Color colorAleatorio = new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256));

            graphics.setColor(colorAleatorio);
            graphics.fillRect(posicionx,posiciony, ancho, alto);

        }
        teclado.leerCaracter();
    }
}
