public class Ejercicio40 {
    public static void main(String[] args){
        double multiplicación = 0.38*4.93;
        double resultado = Math.pow(multiplicación, -0.36);
        long resultadoR = Math.round(resultado);
        System.out.println("Resultado sin redondear: " + resultado);
        System.out.println("Resultado con redondear: " + resultadoR);
    }
}
