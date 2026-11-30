public class Practica9 {
    public static String resultado(boolean finSemana, int horaA, int horaD){
        int restante = horaA - horaD;
        return (finSemana)? "Es fin de semana puedes seguir durmiendo":
                (horaA>=horaD)? "Es hora de levantarse": "Puedes seguir durmiendo " + restante + " horas";
    }
    public static void main(String[] args){
        int horaActual1 = 7;
        int horaDespertar1 = 7;
        boolean esFinDeSemana1 = false;
        System.out.println("Primera persona puede: " + resultado(esFinDeSemana1, horaActual1, horaDespertar1));

        int horaActual2 = 9;
        int horaDespertar2 = 7;
        boolean esFinDeSemana2 = true;
        System.out.println("Segunda persona puede: " + resultado(esFinDeSemana2, horaActual2, horaDespertar2));
    }
}
