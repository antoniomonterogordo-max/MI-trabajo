import java.util.Scanner;

public class ProgramaEjemplo {
    public static int suma(int a, int b){
        return a + b;
    }
    public static int resta(int a, int b){
        return a - b;
    }
    public static int producto(int a, int b){
        return a * b;
    }
    public static int maximo(int a, int b){
        int maximo = 0;
        if (a>b){
            maximo = a;
        }else{
            maximo = b;
        }
        return maximo;
    }
    public static int minimo(int a, int b){
        int minimo = 0;
        if (a>b){
            minimo = a;
        }else{
            minimo = b;
        }
        return minimo;
    }

    public static void mostrarMenu(){
        System.out.println("""
                Elige la operación que quieres realizar
                1. Suma
                2. Diferencia
                3. Producto
                4. Maximo
                5. Mínimo
                """);
    }
    public static void main(String[] args){
        System.out.println("Introduce un número: ");
        int num1 = new Scanner(System.in).nextInt();
        System.out.println("Introduce otro número: ");
        int num2 = new Scanner(System.in).nextInt();

        mostrarMenu();
        int resultado = 0;
        int opcion = new Scanner(System.in).nextInt();
        if (opcion != 1 && opcion != 2 && opcion !=3 && opcion != 4 && opcion != 5){
            System.out.println("Error: operacion incorrecta");
        }else{
            if (opcion == 1) {
                resultado = suma(num1, num2);
            }else if (opcion == 2){
                resultado = resta(num1, num2);
            }else if (opcion == 3){
                resultado = producto(num1, num2);
            }else if (opcion == 4){
                resultado = maximo(num1, num2);
            }else{
                resultado = minimo(num1, num2);
            }
            System.out.println("El resultado es: " + resultado);
        }
    }
}
