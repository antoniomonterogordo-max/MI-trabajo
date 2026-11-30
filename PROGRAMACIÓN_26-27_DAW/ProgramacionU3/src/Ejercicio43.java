import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ejercicio43 {
    public static void main(String[] args) {
        LocalDate fechaActual = LocalDate.now();

        DateTimeFormatter barras = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter guiones = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("Formato día/mes/año: " + fechaActual.format(barras));
        System.out.println("Formato día-mes-año: " + fechaActual.format(guiones));
    }
}