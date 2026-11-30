import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.PlayList;
import bpc.daw.reproductor.Reproductor;

import java.io.IOException;

public class Ejercicio33 {
    public static void main(String[] args){
        PlayList p1 = new PlayList();
        p1.setTitulo("Lista de Ejemplo");

        ArchivoMP3 a2 = new ArchivoMP3("cancion1");
        ArchivoMP3 a3 = new ArchivoMP3("cancion 2");
        ArchivoMP3 a4 = new ArchivoMP3("cancion 3");



        p1.añadir(a2);
        p1.añadir(a3);
        p1.añadir(a4);

        try {
            p1.guardar("lista_ejemplo.txt");
        } catch (IOException e) {
            System.out.println("No se pudo guardar la lista: " + e.getMessage());
        }
        Reproductor rep = new Reproductor(p1, true, true);
        rep.play();

    }
}
