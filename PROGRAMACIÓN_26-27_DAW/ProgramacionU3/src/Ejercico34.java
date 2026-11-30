public class Ejercico34 {
    public static void main(String[] args){
        double raiz = Math.sqrt(150);
        double elevado = Math.pow(2.0, 9.0);
        double ln = Math.log(6.0);
        double salida = elevado/ln;
        double cos = Math.cos(0.16);
        double paso1 = Math.toRadians(45);
        double sen = Math.sin(paso1);
        System.out.println("Raiz de 150: " + raiz);
        System.out.println("2 elevado a 9, dividido entre ln de 6: " + salida);
        System.out.println("Coseno de 0,16 radianes: " + cos);
        System.out.println("Seno de 45: " + sen);
    }
}
