import bpc.daw.objetos.DepositoAgua;

public class Ejercicio5 {
    public static void main(String[] args){
        DepositoAgua d1 = new DepositoAgua(5, 20);
        d1.dibujar();
        DepositoAgua d2 = new DepositoAgua(15, 20);
        d2.dibujar();

        d1.retirarLitro();
        d1.retirarLitro();
        d1.retirarLitro();
        d1.retirarLitro();
        d1.retirarLitro();
        d2.añadirLitro();
        d2.añadirLitro();
        d2.añadirLitro();
        d2.añadirLitro();
        d2.añadirLitro();
        d1.dibujar();
        d2.dibujar();
    }
}
