import com.jd.examen.*;

import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class PruebaEj47 {
    public static void main(String[] args){
        Cocinero Miguel = new Cocinero("Miguel");
        Cocinero Joaquin = new Cocinero("Joaquin");

        LibroCocina recetasCaseras = LibroCocina.getLibro("Recetas caseras");
        LibroCocina recetasFaciles = LibroCocina.getLibro("Recetas fáciles");
        LibroCocina recetasRapidas = LibroCocina.getLibro("Comida rápida");


        Receta pollo = recetasCaseras.getReceta("Pollo con patatas");
        Receta ensalada = recetasCaseras.getReceta("Ensalada mixta");
        Receta helado = recetasRapidas.getReceta("Helado");
        Receta tarta = recetasRapidas.getReceta("Tarta");

        Receta champiñones = recetasFaciles.getReceta("Champiñones");
        Receta natillas = recetasFaciles.getReceta("Natillas");
        Receta batido = recetasFaciles.getReceta("Batido de frutas");
        Receta lentejas = recetasFaciles.getReceta("Lentejas");
        Receta pizza = recetasRapidas.getReceta("Pizza");

        Miguel.aprenderReceta(pollo);
        Miguel.aprenderReceta(ensalada);
        Miguel.aprenderReceta(helado);
        Miguel.aprenderReceta(tarta);

        Joaquin.aprenderReceta(champiñones);
        Joaquin.aprenderReceta(natillas);
        Joaquin.aprenderReceta(batido);
        Joaquin.aprenderReceta(lentejas);
        Joaquin.aprenderReceta(pizza);

        TuristaBuilder turistaBuilder = new TuristaBuilder();
        turistaBuilder.setTipoPelo(Turista.PELO_CORTO);
        turistaBuilder.setSexo(Turista.HOMBRE);
        turistaBuilder.setColorPelo(Color.black);
        turistaBuilder.setTieneGafas(true);
        turistaBuilder.setNombre("Juan");
        Turista turista = turistaBuilder.build();

        System.out.println("""
                Restaurante Hemerejildo.¿Qué quieres comer?
                1) Ensalada mixta + pollo con patatas + Natillas
                2) Ensalada mixta + pizza + Helado
                3) Menú del día""");
        boolean hayMenu = false;
        String opción = new Scanner(System.in).nextLine();
        Plato primerPlato = null;
        Plato segundoPlato = null;
        Plato tercerPLato = null;
        try{
            if (opción.equals("1")){
                hayMenu = true;
                primerPlato = Miguel.cocinar(ensalada);
                segundoPlato = Miguel.cocinar(pollo);
                tercerPLato = Joaquin.cocinar(natillas);
            }else if (opción.equals("2")){
                hayMenu = true;
                primerPlato = Miguel.cocinar(ensalada);
                segundoPlato = Joaquin.cocinar(pizza);
                tercerPLato = Miguel.cocinar(helado);
            } else if (opción.equals("3")) {
                MenuDelDia menuDelDia = new MenuDelDia();
                Receta primero = menuDelDia.getPrimero();
                Receta segundo = menuDelDia.getSegundo();
                Receta postre = menuDelDia.getPostre();
                if (Miguel.sabeCocinar(primero.getNombre())|| Joaquin.sabeCocinar(primero.getNombre())&&
                        Miguel.sabeCocinar(segundo.getNombre())|| Joaquin.sabeCocinar(segundo.getNombre())&&
                        Miguel.sabeCocinar(postre.getNombre())|| Joaquin.sabeCocinar(postre.getNombre())){
                    hayMenu = true;
                    primerPlato = (Miguel.sabeCocinar(primero.getNombre()))? Miguel.cocinar(menuDelDia.getPrimero()): Joaquin.cocinar(menuDelDia.getSegundo());
                    segundoPlato = (Miguel.sabeCocinar(segundo.getNombre()))? Miguel.cocinar(menuDelDia.getSegundo()): Joaquin.cocinar(menuDelDia.getSegundo());
                    tercerPLato = (Miguel.sabeCocinar(postre.getNombre()))? Miguel.cocinar(menuDelDia.getPostre()): Joaquin.cocinar(menuDelDia.getPostre());

                }else {
                    System.out.println("Hoy no hay menú del día");
                }
            }else {
                System.out.println("Opción no válida");
            }
        } catch (RecetaException e) {
            System.out.println(e.getMessage());
        }
        try {
            File file = new File("Factura.txt");
            PrintWriter printWriter = new PrintWriter(file);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            LocalDateTime ahora = LocalDateTime.now();
            printWriter.print(ahora.format(formato));
            printWriter.print("Primer plato: " + primerPlato.getNombre());
            printWriter.print("Segundo plato: " + segundoPlato.getNombre());
            printWriter.print("Tercer plato: " + tercerPLato.getNombre());
            int precio = primerPlato.getPrecio() + segundoPlato.getPrecio() + tercerPLato.getPrecio();
            printWriter.print("Tienes que pagar: " + precio);
            printWriter.close();

            turista.comer(primerPlato);
            turista.comer(segundoPlato);
            turista.comer(tercerPLato);
            System.out.println("¿Cuanto dinero tienes?: ");
            int vuelta = turista.getDinero()-precio;
            if (vuelta>=0){
                turista.pagar(precio);
                System.out.println("El dinero que le queda es: " + turista.getDinero());
            }else {
                System.out.println("No tiene suficiente dinero, le faltan: " + (-vuelta) +
                        ". Tiene que lavar los platos");
                turista.pagar(turista.getDinero());
                primerPlato.lavar();
                segundoPlato.lavar();
                tercerPLato.lavar();
                if (!primerPlato.estaSucio() && !segundoPlato.estaSucio() && !tercerPLato.estaSucio()){
                    System.out.println("Siguen estando limpios");
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
