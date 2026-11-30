public class Ejercicio19 {

    public static double paga1(int n1){
        return (n1*12.75)/20.0;
    }

    public static double paga2(int n2){
        return (n2*12.75)/20.0;
    }

    public static double dineroTotal(int n1, int n2){
        return (paga1(n1)+paga2(n2)+12.75)*4;
    }

    public static double porcentajeGastado(int n1, int n2){
        double ganaMes = 1200;
        return dineroTotal(n1,n2) * 100 / ganaMes;
    }

    public static void mensaje (int n1, int n2){
        System.out.println("La paga del de 15 años es "+paga1(n1));
        System.out.println("La paga del de 18 años es "+paga2(n2));
        System.out.println("El gasto en pagas en un mes es "+dineroTotal(n1,n2));
        System.out.println("El porcentaje de gasto es "+porcentajeGastado(n1,n2)+"%");
    }

    public static void main(String[] args){
        paga1(15);
        paga2(18);
        dineroTotal(15,18);
        porcentajeGastado(15,18);
        mensaje(15,18);

    }
}
