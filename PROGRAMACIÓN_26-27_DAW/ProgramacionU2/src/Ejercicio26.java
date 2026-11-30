public class Ejercicio26 {
    public static String finSemana(boolean dia, int horaAct, int horaDesp) {
        int horas = horaDesp - horaAct;
        return (dia) ? "Es fin de semana. Puedes seguir durmiendo" :
                (horaAct >= horaDesp) ? "Es hora de levantarse" : "Puedes seguir durmiendo " + horas + " horas";
    }

    public static void main(String[] args) {
        int horaActual = 7;
        int horaDespertar = 7;
        boolean esFinDeSemana = false;

        int horaActual2 = 9;
        int horaDespertar2 = 7;
        boolean esFinDeSemana2 = true;

        System.out.println("El primer usuario puede " + finSemana(esFinDeSemana, horaActual, horaDespertar));
        System.out.println("El primer usuario puede " + finSemana(esFinDeSemana2, horaActual2, horaDespertar2));
    }
}
