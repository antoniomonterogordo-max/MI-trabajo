import bpc.daw.objetos.MarcadorMejorado;

public class Ejercicio45 {
    public static void main(String[] args){
        String equipoloc = "Estudiantes";
        String equipovis = "CB Granada";
        MarcadorMejorado equipos = new MarcadorMejorado(equipoloc, equipovis);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL, MarcadorMejorado.TIRO_LIBRE);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE, MarcadorMejorado.TRIPLE);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL, MarcadorMejorado.TIRO_LIBRE);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE, MarcadorMejorado.TIRO_LIBRE);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE, MarcadorMejorado.TRIPLE);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL, MarcadorMejorado.NORMAL);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL, MarcadorMejorado.NORMAL);
        equipos.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE, MarcadorMejorado.TIRO_LIBRE);

        System.out.println(equipos.getNombreLocal() + " tiene " + equipos.getPuntosLocal() + " puntos");
        System.out.println(equipos.getNombreVisitante() + " tiene " + equipos.getPuntosVisitante() + " puntos");
        System.out.println("Va ganando: " + equipos.getNombreEquipoGanador() + " y va perdiendo " + equipos.getNombreEquipoPerdedor());

    }
}
