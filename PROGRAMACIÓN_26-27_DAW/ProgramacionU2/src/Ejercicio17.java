public class Ejercicio17 {
    public static String resultado(int numero){
        return (numero % 2 == 0)? "Si": "No";
    }
    public static void main(String[] args){
        int primerNum = 5;
        int segundoNum = 8;
        int tercerNum = 26;
        int cuartoNum = 0;
        int quintoNum = -3;
        int sextoNum = 9;

        System.out.println("¿El numero " + primerNum + " es par? " + resultado(primerNum));
        System.out.println("¿El numero " + segundoNum + " es par? " + resultado(segundoNum));
        System.out.println("¿El numero " + tercerNum + " es par? " + resultado(tercerNum));
        System.out.println("¿El numero " + cuartoNum + " es par? " + resultado(cuartoNum));
        System.out.println("¿El numero " + quintoNum + " es par? " + resultado(quintoNum));
        System.out.println("¿El numero " + sextoNum + " es par? " + resultado(sextoNum));
    }
}
