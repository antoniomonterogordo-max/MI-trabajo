package Ejercicio31;

import bpc.daw.musica.*;

import java.util.Scanner;

public class Ejercicio31 {
    public static Instrumento opcionInstrumento (String opcion){
        Instrumento instrumento = null;
        if(opcion.equals("1")){
            instrumento = new Piano();
        } else if (opcion.equals("2")) {
            instrumento = new Guitarra();
        } else if (opcion.equals("3")) {
            instrumento = new Xilofono();
        }else {
            System.out.println("Opcion incorrecta");
        }
        return instrumento;
    }

    public static Cancion getEstrellita(){
        NotaMusical nota1 = new NotaMusical(0,2);
        NotaMusical nota2 = new NotaMusical(4,2);
        NotaMusical nota3 = new NotaMusical(5,2);
        NotaMusical nota4 = new NotaMusical(4,1);
        NotaMusical nota5 = new NotaMusical(3,3);
        NotaMusical nota6 = new NotaMusical(2,3);
        NotaMusical nota7 = new NotaMusical(1,4);
        NotaMusical nota8 = new NotaMusical(2,4);
        NotaMusical nota9 = new NotaMusical(3,4);
        Cancion cancion = new Cancion("Estrellita");
        cancion.añadir(nota1);
        cancion.añadir(nota1);
        cancion.añadir(nota2);
        cancion.añadir(nota2);
        cancion.añadir(nota3);
        cancion.añadir(nota3);
        cancion.añadir(nota4);
        cancion.añadir(nota5);
        cancion.añadir(nota5);
        cancion.añadir(nota6);
        cancion.añadir(nota7);
        cancion.añadir(nota8);
        cancion.añadir(nota9);
        cancion.añadir(nota7);

        return cancion;
    }
    public static void main(String[] args){
        Cancion estrellita = getEstrellita();


        String opcion = new Scanner(System.in).nextLine();
        Instrumento instrumento = opcionInstrumento(opcion);
        instrumento.reproducir(estrellita);
    }
}
