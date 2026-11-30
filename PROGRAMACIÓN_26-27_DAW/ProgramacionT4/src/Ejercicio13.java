import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        int mayor = 0;
        int menor = 10;
        int suma = 0;
        int contador = 0;

        System.out.println("Dame una nota (-1 para terminar)");
        int nota = new Scanner(System.in).nextInt();

        while (nota != -1) {
            if (nota >= 0 && nota <= 10) {
                suma = suma + nota;
                contador++;

                if (nota > mayor) {
                    mayor = nota;
                }
                if (nota < menor) {
                    menor = nota;
                }
            } else {
                System.out.println("Nota no válida, debe estar entre 0 y 10");
            }

            System.out.println("Dame una nota (-1 para terminar)");
            nota = new Scanner(System.in).nextInt();
        }

        if (contador > 0) {
            double media = suma / contador;
            System.out.println("Nota mayor: " + mayor);
            System.out.println("Nota menor: " + menor);
            System.out.println("Nota media: " + media);
        } else {
            System.out.println("No se ha introducido ninguna nota");
        }
    }
}
