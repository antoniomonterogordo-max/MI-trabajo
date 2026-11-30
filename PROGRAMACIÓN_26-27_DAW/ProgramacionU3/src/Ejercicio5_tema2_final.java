import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class Ejercicio5_tema2_final {
    public static void main(String[] args){
        Consola consola = new Consola();
        Teclado teclado = consola.getTeclado();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics graphics = canvas.getGraphics();
        //dibujo el rectangulo azul
        graphics.setColor(Color.BLUE);
        graphics.fillRect(0, 0, 640, 480);
        //dibujo wl rectangulo verde
        graphics.setColor(Color.GREEN);
        graphics.fillRect(0, 400, 640, 80);
        //dibujo el circulo
        graphics.setColor(Color.YELLOW);
        graphics.fillOval(120, 90, 100, 100);


        teclado.leerCaracter();
    }
}
