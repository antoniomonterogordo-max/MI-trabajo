import bpc.daw.objetos.DepositoAgua;

public class PruebaEj12 {
    public static boolean depositoVacio(DepositoAgua depositoAgua){
        if (depositoAgua.getCantidadActual()==0){
            return true;
        }else {
            return false;
        }
    }
    public static void main(String[] args){
        DepositoAgua depositoAgua = new DepositoAgua(0, 100);
        System.out.println("¿Esta el deposito vacio?");
        System.out.println(depositoVacio(depositoAgua));
    }
}
