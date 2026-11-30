import java.util.Scanner;

public class Ejercicio5 {
    public static double salida(double temp, String tipo, int opcion){
        double resultado = 0;
        if (tipo == "K" || tipo =="F" || tipo == "C"){
            if (opcion == 1 || opcion == 2 || opcion==3){
                if (opcion==1){
                    System.out.println("""
                            Dime si quieres pasar de F a C o al reves
                            1-F a C
                            2-C a F""");
                    int elegido1 = new Scanner(System.in).nextInt();
                    if (elegido1==1){
                        resultado = (5.0*(temp-32))/9.0;
                    }else if (elegido1==2){
                        resultado = (9.0/5.0)*temp+32;
                    }else{
                        System.out.println("numero no valido");
                    }
                }
                else if (opcion==2){
                    System.out.println("""
                            Dime si quieres pasar de F a C o al reves
                            1-C a K
                            2-K a C""");
                    int elegido1 = new Scanner(System.in).nextInt();
                    if (elegido1==1){
                        resultado = temp+273.15;
                    }else if (elegido1==2){
                        resultado = temp-273.15;
                    }else{
                        System.out.println("numero no valido");
                    }
                }
                else {
                    System.out.println("""
                            Dime si quieres pasar de F a C o al reves
                            1-F a K
                            2-K a F""");
                    int elegido1 = new Scanner(System.in).nextInt();
                    if (elegido1==1){
                        double primerpaso1 =(5.0*(temp-32))/9.0;
                        resultado = primerpaso1+273.15;
                    }else if (elegido1==2){
                        double primerpaso2 = temp-273.15;
                        resultado = (9.0/5.0)*primerpaso2+32;
                    }else{
                        System.out.println("numero no valido");
                    }
                }
            }else {
                System.out.println("Numero incorrecto");
            }
        }else {
            System.out.println("letra no correcta");
        }
        return resultado;
    }
    public static void main(String[] args){
        System.out.println("Dime una temperatura: ");
        double temperatura = new Scanner(System.in).nextDouble();
        System.out.println("Dime en que medida lo quieres(K, C o F): ");
        String tipo = new Scanner(System.in).nextLine();
        System.out.println("""
                Dime como quieres pasarlo
                1-C a F
                2-C a K
                3-F a K""");
        int pasar = new Scanner(System.in).nextInt();

        System.out.println("Ha salido que: " + salida(temperatura, tipo, pasar));
    }
}
