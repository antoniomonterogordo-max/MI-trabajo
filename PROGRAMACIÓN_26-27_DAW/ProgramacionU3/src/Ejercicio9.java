import bpc.daw.objetos.MarcadorBaloncesto;

public class Ejercicio9 {
    public static void main(String[] args){
        MarcadorBaloncesto e1 = new MarcadorBaloncesto("Estudiantes", "CB Granada");
        System.out.println("Puntos locales " + e1.getNombreLocal() + " : " + e1.getPuntosLocal() + " puntos");
        System.out.println("Puntos visitantes " + e1.getNombreVisitante() + " : " + e1.getPuntosVisitante() + " puntos");
        e1.anotarCanasta('E', 2);
        e1.anotarCanasta('C', 3);
        e1.anotarCanasta('E', 2);
        e1.anotarCanasta('C', 3);
        e1.anotarCanasta('C', 2);
        e1.anotarCanasta('E', 1);
        e1.anotarCanasta('E', 1);
        e1.anotarCanasta('C', 3);


        System.out.println("Puntos locales " + e1.getNombreLocal() + " : " + e1.getPuntosLocal() + " puntos");
        System.out.println("Puntos visitantes " + e1.getNombreVisitante() + " : " + e1.getPuntosVisitante() + " puntos");

        if (e1.getPuntosVisitante() > e1.getPuntosLocal()){
            System.out.println("El equipo " + e1.getNombreVisitante() + " va ganando con: " + e1.getPuntosVisitante());
        }else if (e1.getPuntosVisitante() < e1.getPuntosLocal()){
            System.out.println("El equipo " + e1.getNombreLocal() + " va ganando con: " + e1.getPuntosLocal());
        }else{
            System.out.println("Estan empatados");
        }
    }
}
