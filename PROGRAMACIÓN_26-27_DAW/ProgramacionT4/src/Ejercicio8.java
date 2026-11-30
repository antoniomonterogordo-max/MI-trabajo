import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;
import com.sun.source.util.Plugin;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Ejercicio8 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics graphics = canvas.getGraphics();
        capaTexto.println("¿Cuantos círculos quieres hacer?: ");
        int cantCirculos = teclado.leerNumeroEntero();

        Random r = new Random();
        if (cantCirculos>0){
            int dibujados = 0;
            int ancho = 1000;
            int alto = 1000;
            int diametro = 100;

            while (dibujados < cantCirculos) {
                int x = r.nextInt(ancho - diametro);
                int y = r.nextInt(alto - diametro);
                Color colorAleatorio = new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256));

                graphics.setColor(colorAleatorio);
                graphics.fillOval(x, y, diametro, diametro);

                dibujados++;

            }
        }else {
            capaTexto.println("Número incorrecto");
        }
        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();
    }
}
