public class Practica2 {
    public static boolean resultado(int numero){
        boolean resultado = numero%2==0;
        if (resultado){
            System.out.println("Si");
        }else{
            System.out.println("No");
        }
        return resultado;
    }
    public static void main(String[] args){
        int primer = 5;
        int segundo = 8;
        int tercer = 26;
        int cuarto = 0;
        int quinto = -3;
        int sexto = 9;

        System.out.println("El numero " + primer + " es par? " + resultado(primer));
        System.out.println("El numero " + segundo + " es par? " + resultado(segundo));
        System.out.println("El numero " + tercer + " es par? " + resultado(tercer));
        System.out.println("El numero " + cuarto + " es par? " + resultado(cuarto));
        System.out.println("El numero " + quinto + " es par? " + resultado(quinto));
        System.out.println("El numero " + sexto + " es par? " + resultado(sexto));
    }
}
