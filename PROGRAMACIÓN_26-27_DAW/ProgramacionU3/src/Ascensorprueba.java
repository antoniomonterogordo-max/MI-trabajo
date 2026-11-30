import bpc.daw.ascensor.Ascensor;
import bpc.daw.ascensor.Persona;
import bpc.daw.ascensor.PlantaIncorrectaException;

import java.util.Scanner;

public class Ascensorprueba {
    public static void main(String[] args){
        System.out.println("Dime la planta");
        int planta = new Scanner(System.in).nextInt();
        System.out.println("Dime tu peso");
        double peso = new Scanner(System.in).nextDouble();
        Ascensor ascensor = new Ascensor(0, 5, 200);
        System.out.println("Como te llamas");
        String nombre = new Scanner(System.in).nextLine();
        Persona p = new Persona(nombre, peso);
        try {
            //ascensor.añadir(p);
            System.out.println("Moviendo a la planta " + planta);
            ascensor.mover(planta);
            System.out.println("Volviendo a la planta de abajo");
            ascensor.mover(0);
        }catch (PlantaIncorrectaException e){
            System.out.println("Error");
        }
    }
}
