import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        CapaCanvas capaCanvas = consola.getCapaCanvas();
        Graphics g = capaCanvas.getGraphics();

        capaTexto.println("Ponme una cantidad de segundos: ");
        int segundos = teclado.leerNumeroEntero();

         final int BARRA_X = 20;
         final int BARRA_Y = 60;
         final int BARRA_ANCHO = 300;
         final int BARRA_ALTO = 20;
        for (int i = 0; i <= segundos; i++) {

            // Regla de tres: total -> 100%  ==  transcurridos -> porcentaje
            int porcentaje =  i * 100 / segundos;
            // Regla de tres: total -> BARRA_ANCHO px  ==  transcurridos -> píxeles
            int pixelsRellenos = i * BARRA_ANCHO / segundos;

            // --- Texto ---
            capaTexto.cls();
            capaTexto.print(0, 0, "Introduzca el número de segundos: " + segundos);
            capaTexto.print(4, 0, "Esperando finalización ... (" + i + " seg de " + segundos + ")");

            // --- Barra ---
            capaCanvas.cls();
            g.setColor(Color.BLACK);
            g.drawRect(BARRA_X, BARRA_Y, BARRA_ANCHO, BARRA_ALTO);        // marco
            g.setColor(Color.BLUE);
            g.fillRect(BARRA_X + 1, BARRA_Y + 1, pixelsRellenos, BARRA_ALTO - 1); // parte completada
            g.setColor(Color.BLACK);
            g.drawString(porcentaje + "%", BARRA_X + BARRA_ANCHO + 8, BARRA_Y + 15);

            if (i < segundos) {
                try {
                    Thread.sleep(1000);   // esperar un segundo

                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
        teclado.leerCaracter();
    }
}
