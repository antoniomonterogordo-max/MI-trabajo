import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.Reproductor;

public class Ejercicio32 {
    public static void main(String[] args){
        ArchivoMP3 mp3 = new ArchivoMP3("C:/musica/cancion.mp3");

        Reproductor reproductor = new Reproductor(mp3, false, false);

        reproductor.play();

        System.out.println("Título: " + mp3.getTitulo());
        System.out.println("Autor: " + mp3.getAutor());
        System.out.println("Duración: " + mp3.getDuracion());

    }
}
