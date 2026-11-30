public class Practica6 {
    public static String salida(int horaA, int horaD, boolean Fin){
        String salida = "";
        if (Fin){
            salida = "Es fin de semana. Puedes seguir durmiendo";
        }else {
            if (horaA>=horaD){
                salida = "Es hora de despertarse";
            }else {
                int horas = horaA-horaD;
                salida = "Todavia puedes dormir: " + horas + "horas";
            }
        }
        return salida;
    }
    public static void main(String[] args){
        int horaActual1 = 7;
        int horaDespertar1 = 7;
        boolean esFinSemana1 = false;
        int horaActual2 = 9;
        int horaDespertar2 = 7;
        boolean esFinSemana2 = true;

        System.out.println(salida(horaActual1, horaDespertar1, esFinSemana1));
        System.out.println(salida(horaActual2, horaDespertar2, esFinSemana2));
    }
}
