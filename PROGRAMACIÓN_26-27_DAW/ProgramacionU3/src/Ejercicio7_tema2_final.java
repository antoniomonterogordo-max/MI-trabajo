import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class Ejercicio7_tema2_final {
    public static void main(String[] args){
        Consola consola = new Consola();
        Teclado teclado = consola.getTeclado();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics graphics = canvas.getGraphics();

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension dimension = toolkit.getScreenSize();
        int ancho = dimension.width;
        int alto = dimension.height;
        int diametro = 50;
        graphics.setColor(Color.RED);
        graphics.drawLine(0,0,ancho,alto);
        graphics.setColor(Color.GREEN);
        graphics.drawLine(0,alto,ancho,0);
        graphics.setColor(Color.YELLOW);
        graphics.drawOval((ancho/2 -diametro/2), (alto/2 -diametro/2), diametro, diametro);
        teclado.leerCaracter();
    }
}
