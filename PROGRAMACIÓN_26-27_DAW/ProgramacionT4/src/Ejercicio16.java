import bpc.daw.objetos.DepositoAgua;

public class Ejercicio16 {
    public static int VaciarDeposito(DepositoAgua depositoAgua, int capacidadMaxima, int capacidadInicial){
        int litrosQuitado = 0;
        for (int i = 0; i<(capacidadMaxima); i++){
            depositoAgua.retirarLitro();
            litrosQuitado++;
        }
        return litrosQuitado;
    }
    public static void main(String[] args) {
        int capacidaMaxima = 1000;
        int capacidaInicial = 1000;
        DepositoAgua depositoAgua = new DepositoAgua(capacidaInicial, capacidaMaxima);
        System.out.println("Se han quitado: " + VaciarDeposito(depositoAgua, capacidaMaxima, capacidaInicial) + " litros");
    }
}
