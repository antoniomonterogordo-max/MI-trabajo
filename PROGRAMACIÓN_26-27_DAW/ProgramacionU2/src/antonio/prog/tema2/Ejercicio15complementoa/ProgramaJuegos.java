package antonio.prog.tema2.Ejercicio15complementoa;

import java.util.Scanner;

public class ProgramaJuegos {
    public static void Mostrarmenu() {
        System.out.println("""
                ¿A qué quieres jugar? Elige una opción.
                1- Adivinar el número secreto
                2- Resolver la suma
                3- El ahorcado""");
    }
    public static void main(String args){
        Mostrarmenu();
        int juego = new Scanner(System.in).nextInt();

        if (juego == 1){
            System.out.println("Has elgido el programa de adivinar el número: ");
            //JuegoAdivinarNumero.resultadoAdivinarNumero;
        }else if(juego == 2){
            System.out.println("Has elegido el programa de la suma: ");
            //JuegoAdivinarSuma.
        }else if(juego == 3){
            System.out.println("Has elegido el programa del ahorcado: ");
            //JuegoAhorcado
        }else{
            System.out.println("Opción no correcta ");
        }

    }
}
