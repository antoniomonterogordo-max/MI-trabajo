package practica;

import java.util.Scanner;

public class MostrarJuego {
    public static void Mostrarmenu(){
        System.out.println("""
                ¿A que quieres jugar? Elige un número.
                1-Adivinar el numero secreto
                2-Resolver una suma
                3-El ahorcado""");
    }
    public static void main(String[] args){
        Mostrarmenu();
        int elecccion = new Scanner(System.in).nextInt();
        if (elecccion == 1){
            AdivinarNumero.jugar();
        }else if (elecccion == 2){
            SumarNumero.jugar();
        }if (elecccion == 3){
            Ahorcado.jugar();
        }else {
            System.out.println("Opcion incorrecta");
        }
    }
}
