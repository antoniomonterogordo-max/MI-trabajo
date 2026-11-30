import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio7 {
    public static CapaFondo resultado(String ruta, CapaFondo cp){
        try {
            File archivo = new File(ruta);
            BufferedImage bf = ImageIO.read(archivo);
            FondoImagen fondo = new FondoImagen(bf);
            fondo.setEscalado(true);
            cp.setFondo(fondo);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return cp;
    }
    public static void main(String[] args){
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        CapaFondo cp = consola.getCapaFondo();
        capaTexto.println("Introduce la ruta de la imagen: ");
        String ruta = teclado.leerCadenaCaracteres();
        capaTexto.println("Introduce la ruta de la otra imagen: ");
        String ruta2 = teclado.leerCadenaCaracteres();
        while(!teclado.teclaPulsada(KeyEvent.VK_S)){
            capaTexto.println("Quieres cambiar la imagen?(S/N): ");
            String salida = teclado.leerCadenaCaracteres();
            if (salida.equalsIgnoreCase("S")){
                resultado(ruta2, cp);
            }else {
                resultado(ruta, cp);
            }


        }
        teclado.leerCaracter();
    }
}
