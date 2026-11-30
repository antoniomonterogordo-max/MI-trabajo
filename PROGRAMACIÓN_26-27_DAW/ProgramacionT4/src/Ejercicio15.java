import bpc.daw.objetos.DepositoAgua;

public class Ejercicio15 {
    public static void main(String[] args) {
        int capacidaMaxima = 1000;
        int capacidaInicial = 0;
        DepositoAgua depositoAgua = new DepositoAgua(capacidaInicial, capacidaMaxima);
        depositoAgua.dibujar();
        for (int i = 0; i<(capacidaMaxima+1);i++){
            depositoAgua.añadirLitro();
        }
        depositoAgua.dibujar();
    }
}
