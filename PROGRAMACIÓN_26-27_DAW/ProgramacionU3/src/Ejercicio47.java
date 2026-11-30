import bpc.daw.ascensor.Persona;
import bpc.daw.mario.Planta;
import com.jd.examen.*;

import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class Ejercicio47 {
    public static void main(String[] args) {
        LibroCocina libro = LibroCocina.getLibro("Recetas");
        Cocinero Miguel = new Cocinero("Miguel");
        Cocinero Joaquin = new Cocinero("Joaquin");

        Miguel.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Pollo con patatas"));
        Miguel.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Ensalada mixta"));
        Miguel.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Helado"));
        Miguel.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Tarta"));

        Joaquin.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Lentejas"));
        Joaquin.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Champiñones"));
        Joaquin.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Natillas"));
        Joaquin.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Batido de frutas"));
        Joaquin.aprenderReceta(LibroCocina.getLibro("Recetas").getReceta("Pizza"));



        String nombre = "Antonio";
        int sexo = Turista.HOMBRE;
        boolean gafas = true;
        Color colorPelo = Color.BLACK;
        int tipoPelo = Turista.PELO_CORTO;
        TuristaBuilder yo = new TuristaBuilder();
        yo.setColorPelo(colorPelo);
        yo.setTipoPelo(tipoPelo);
        yo.setSexo(sexo);
        yo.setNombre(nombre);
        yo.setTieneGafas(gafas);
        yo.build();

        Plato primerPlato = null;
        Plato segundoPlato = null;
        Plato postre = null;

        System.out.println("""
                Menu hemerejildo
                1- Ensalada mixta, pollo con patatas y natillas
                2- Ensalada mixta, pizza y helado
                3- Menu del día""");
        int opcion = new Scanner(System.in).nextInt();
        try {
            if (opcion == 1 || opcion == 2) {
                primerPlato = Miguel.cocinar(libro.getReceta("Ensalada mixta"));
                System.out.println(primerPlato.getNombre());

                if (opcion == 1) {
                    segundoPlato = Miguel.cocinar(libro.getReceta("Pollo con patatas"));
                    postre = Joaquin.cocinar(libro.getReceta("Natillas"));
                    System.out.println(segundoPlato.getNombre());
                    System.out.println(postre.getNombre());
                } else {
                    segundoPlato = Joaquin.cocinar(libro.getReceta("Pizza"));
                    postre = Miguel.cocinar(libro.getReceta("Helado"));
                    System.out.println(segundoPlato.getNombre());
                    System.out.println(postre.getNombre());
                }
            }
            else if(opcion == 3) {
                MenuDelDia m1 =  new MenuDelDia();
                Receta r1 = m1.getPrimero();
                Receta r2 = m1.getSegundo();
                Receta r3 = m1.getPostre();

                System.out.println(Miguel.sabeCocinar(r1.getNombre()));
                System.out.println(Miguel.sabeCocinar(r2.getNombre()));
                System.out.println(Miguel.sabeCocinar(r3.getNombre()));

                System.out.println(Joaquin.sabeCocinar(r1.getNombre()));
                System.out.println(Joaquin.sabeCocinar(r2.getNombre()));
                System.out.println(Joaquin.sabeCocinar(r3.getNombre()));
            }else {
                System.out.println("Opcion no permitida");
            }
        }
        catch (RecetaException e) {
            System.out.println("No se pudo cocinar: " + e.getMessage());
        }

    }
}
