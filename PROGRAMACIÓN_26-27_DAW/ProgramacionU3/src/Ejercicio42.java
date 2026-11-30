import java.text.NumberFormat;

public class Ejercicio42 {
    public static void main(String[] args) {
        double arctn = Math.atan(1.0);
        double pi = 4 * arctn;

        NumberFormat nf = NumberFormat.getInstance();
        nf.setMinimumFractionDigits(4);
        nf.setMaximumFractionDigits(4);

        System.out.println("El valor de pi es: " + nf.format(pi));
    }
}





