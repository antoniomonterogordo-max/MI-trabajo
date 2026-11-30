import java.util.Scanner;

public class Practica7 {
    public static int dia(int d){
        int precio = 0;
        if (d>=1 && d<=7){
            if (d>=1 && d<=5){
                precio = 10;
            }else {
                precio = 15;
            }
        }else {
            System.out.println("Dia incorrecto");
        }
        return precio;
    }
    public static double precio(int edad){
        return (edad<=3)? 0: (edad<=6)? 0.4: (edad<=10)? 0.6: (edad<=12)? 0.7: 1;
    }
    public static double vip(boolean vip){
        return (vip)? 0.95: 1;
    }
    public static void main(String[] args){
        int Belen = 15;
        int Teresa = 14;
        int Jose = 7;
        boolean JoseV = true;
        int Maria =14;
        boolean MariaV = true;
        int Estrella = 12;
        System.out.println("Dime un dia de la semana(1-7): ");
        int dia = new Scanner(System.in).nextInt();

        System.out.println("Belen precio:  " + dia(dia)*precio(Belen));
        System.out.println("Belen precio:  " + dia(dia)*precio(Teresa));
        System.out.println("Belen precio:  " + dia(dia)*precio(Jose)*vip(JoseV));
        System.out.println("Belen precio:  " + dia(dia)*precio(Maria)*vip(MariaV));
        System.out.println("Belen precio:  " + dia(dia)*precio(Estrella));
    }
}
