import bpc.fantasmas.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){
        JuegoFantasmas juegoFantasmas = new JuegoFantasmas();
        ControladorTeclado controladorTeclado = new ControladorTeclado(KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT);

        ControladorRandom controladorRandom = new ControladorRandom();
        System.out.println("Dime el estilo del fantasma del primer jugador(1-4)");
        int estilo1 = new Scanner(System.in).nextInt();
        System.out.println("Dime el estilo del fantasma del segundo jugador(1-4)");
        int estilo2 = new Scanner(System.in).nextInt();

        System.out.println("Dime el número de columnas");
        int columnas = new Scanner(System.in).nextInt();
        System.out.println("Dime el número de filas");
        int filas = new Scanner(System.in).nextInt();

        System.out.println("La dificultad del juego(0=facil, 1=normal, 2=dificil)");
        int dificultad = new Scanner(System.in).nextInt();

        Tablero tablero1 = new Tablero(filas, columnas);
        juegoFantasmas.setTablero(tablero1);
        Moneda moneda = Moneda.crearMoneda();
        Posicion posMoneda = new Posicion(15, 15);
        moneda.setPosicion(posMoneda);
        tablero1.setMoneda(moneda);



        Posicion posicion1 = new Posicion(0,0);
        Posicion posicion2 = new Posicion(30,30);
        Fantasma fantasma1 = null;
        Fantasma fantasma2 = null;
        if (estilo1 == 1){
             fantasma1 = tablero1.crearFantasma(posicion1, EstiloFantasma.FANTASMA1);
        } else if (estilo1 == 2) {
             fantasma1 = tablero1.crearFantasma(posicion1, EstiloFantasma.FANTASMA2);

        }else if (estilo1 == 3) {
             fantasma1 = tablero1.crearFantasma(posicion1, EstiloFantasma.FANTASMA3);

        }else if (estilo1 == 4) {
             fantasma1 = tablero1.crearFantasma(posicion1, EstiloFantasma.FANTASMA4);
        }if (estilo2 == 1){
             fantasma2 = tablero1.crearFantasma(posicion2, EstiloFantasma.FANTASMA1);
        }else if(estilo2 ==2){
             fantasma2 = tablero1.crearFantasma(posicion2, EstiloFantasma.FANTASMA2);

        } else if (estilo2==3) {
             fantasma2 = tablero1.crearFantasma(posicion2, EstiloFantasma.FANTASMA3);

        } else if (estilo2==4) {
             fantasma2 = tablero1.crearFantasma(posicion2, EstiloFantasma.FANTASMA4);

        } else {
            System.out.println("Numero de fantasma incorrecto");
        }
        if (dificultad==0){
            fantasma2.getCerebro().setControlador(controladorRandom);
        } else if (dificultad==2) {
            ControladorLineal controladorLinealN = new ControladorLineal(moneda, 300);
            fantasma2.getCerebro().setControlador(controladorLinealN);
        } else {
            ControladorLineal controladorLinealD = new ControladorLineal(moneda, 100);
            fantasma2.getCerebro().setControlador(controladorLinealD);
        }

        Posicion posMarcadorA = new Posicion(1,1);
        Marcador marcador = new Marcador(tablero1, Color.BLUE);
        marcador.setPosicion(posMarcadorA);

        Posicion posMarcadorB = new Posicion(1,1);
        Marcador marcadorB = new Marcador(tablero1, Color.BLUE);
        marcadorB.setPosicion(posMarcadorB);

        fantasma1.vincular(marcador);
        fantasma2.vincular(marcadorB);



        fantasma1.getCerebro().setControlador(controladorTeclado);

        juegoFantasmas.iniciarJuego();


    }
}
