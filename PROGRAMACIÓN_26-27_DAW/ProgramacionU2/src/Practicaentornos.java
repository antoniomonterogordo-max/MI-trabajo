import java.util.Scanner;
public class Practicaentornos {
    public static double convertirCaF(int gradosC){
        double conversion = (9/5) * gradosC + 32;
        return conversion;
    }

    public static String obtenerSensacionTermicaF(double gradosF){
        return gradosF < 50 ? "Frío" :
                50 <= gradosF && gradosF < 77 ? "Templado" : "Caluroso";
    }

    public static String obtenerSensacionTermicaC(int gradosC){
        double gradosF = convertirCaF(gradosC);
        String sensacion = obtenerSensacionTermicaF(gradosF);
        return sensacion;
    }

    public static void main(String[] args) {
        System.out.println("Introduce la temperatura de la habitación (°C)");
        int gradosC = new Scanner(System.in).nextInt();
        String sensacion = obtenerSensacionTermicaC(gradosC);
        System.out.println("La sensación térmica es: "+sensacion);
    }
}
