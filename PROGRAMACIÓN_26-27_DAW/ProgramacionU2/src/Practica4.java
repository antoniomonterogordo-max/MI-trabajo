import java.util.Scanner;

public class Practica4 {
    public static void tipoFigura(int opcion){
        double resultadoa = 0;
        double resultadop = 0;
        double pi = 3.14159;
        if (opcion == 1){
            System.out.println("Cuanto es el radio");
            double radio = new Scanner(System.in).nextInt();
            if( radio > 0){
                resultadop = 2*pi*radio;
                resultadoa = pi *(radio*radio);
            }else {
                System.out.println("Resultado incorrecto");
            }
        }else if (opcion == 2){
            System.out.println("Dime la longitud del lado a");
            double ladoA = new Scanner(System.in).nextInt();
            System.out.println("Dime la longitud del lado b");
            double ladoB = new Scanner(System.in).nextInt();
            System.out.println("Dime la longitud del lado c");
            double ladoC = new Scanner(System.in).nextInt();
            if (ladoA>0 && ladoB>0 && ladoC>0){
                resultadop = ladoA + ladoB + ladoC;
                if ((ladoA+ladoB)>ladoC){
                    resultadoa = (ladoA*ladoB)/2;
                } else if ((ladoA+ladoC)>ladoB) {
                    resultadoa = (ladoA*ladoC)/2;
                }else {
                   resultadoa = (ladoB*ladoC)/2;
                }

            }else {
                System.out.println("Resultado incorrecto");
            }
        }else if (opcion == 3){
            System.out.println("Dime lo que mide la base");
            double base = new Scanner(System.in).nextDouble();
            System.out.println("Dime lo que mide la altura");
            double altura = new Scanner(System.in).nextDouble();
            if (base>0 && altura>0){
                resultadop = 2*(base+altura);
                resultadoa = base*altura;
            }else {
                System.out.println("Resultado incorrecto");
            }
        }else if (opcion == 4){
            System.out.println("Dime lo que mide un lado");
            double lado = new Scanner(System.in).nextDouble();
            if (lado>0){
                resultadoa = lado*lado;
                resultadop = lado*4;
            }else {
                System.out.println("Resultado no correcto del lado");
            }
        }else {
            System.out.println("Opcion no correcta");
        }
        System.out.println("Área: " + resultadoa);
        System.out.println("Perímetro: " + resultadop);
    }
    public static void main(String[] args){
        System.out.println("Elige una figura");
        System.out.println("1-circulo 2-triángulo 3-rectángulo 4-cuadrado");
        int opcion = new Scanner(System.in).nextInt();

        tipoFigura(opcion);
    }
}
