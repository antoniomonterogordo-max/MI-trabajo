import bpc.daw.consola.*;

import java.awt.*;

public class Ejercicio2_tema2_final {
    public static void main(String[] args){
        Consola c1 = new Consola();
        CapaTexto cap1 = c1.getCapaTexto();
        Teclado teclado = c1.getTeclado();
        cap1.println("Ponme los colores de rgb que quieres(0-255): ");

        cap1.println("Dame el red");
        int leer = teclado.leerNumeroEntero();
        cap1.println("Dame el green");
        int leer2 = teclado.leerNumeroEntero();
        cap1.println("Dame el blue");
        int leer3 = teclado.leerNumeroEntero();
        if (leer<0 || leer>255 || leer2<0 || leer2>255 ||leer3<0 || leer3>255){
            System.out.println("Numero incorrecto");
        }else {
            CapaFondo fondo = c1.getCapaFondo();
            FondoColorSolido fondoC = new FondoColorSolido(leer, leer2, leer3);
            fondo.setFondo(fondoC);

        }
        teclado.leerCaracter();
    }
}
