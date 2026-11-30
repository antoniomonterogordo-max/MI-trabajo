import java.util.Scanner;

public class Eejercicio4 {
    public static int horaJapon(int hora, int minutos, boolean verano){
        int resultado = 0;
        if (hora >=0 || hora <24){
            if (minutos >=0 || minutos <60){
                if (verano){
                    resultado = hora+8;
                }else {
                    resultado = hora+7;
                }
            }else {
                System.out.println("minutos incorrectos");
            }
        }else{
            System.out.println("Hora incorrecta");
        }
        return resultado;
    }
    public static void main(String[] args){
        System.out.println("Dime que hora es(0-23): ");
        int hora = new Scanner(System.in).nextInt();
        System.out.println("Dime que minuto es(0-59): ");
        int minutos = new Scanner(System.in).nextInt();
        System.out.println("Dime si es verano o no(true o false): ");
        boolean verano = new Scanner(System.in).nextBoolean();

        System.out.println("Ha salido que: " +horaJapon(hora, minutos, verano));
    }
}
