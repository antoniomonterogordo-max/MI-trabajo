public class Ejercicio10 {

    public static boolean Acceso(boolean bachillerato, boolean gradoMedio, boolean pruebaAcceso, boolean mayor17){
        return bachillerato || gradoMedio || (pruebaAcceso && mayor17);
    }
    public static void main(String[] argst){
        boolean luisBachillerato = false;
        boolean luisGradoMedio = true;
        boolean luisPruebaAcceso = false;
        boolean luisMayor17 = true;

        boolean mariaBachillerato = true;
        boolean mariaGradoMedio = false;
        boolean mariaPruebaAcceso = false;
        boolean mariaMayor17 = false;

        boolean lolaBachillerato = true;
        boolean lolaGradoMedio = false;
        boolean lolaPruebaAcceso = false;
        boolean lolaMayor17 = true;

        boolean luisAcceso = Acceso(luisBachillerato, luisGradoMedio, luisPruebaAcceso, luisMayor17);
        boolean mariaAcceso = Acceso(mariaBachillerato, mariaGradoMedio, mariaPruebaAcceso, mariaMayor17);
        boolean lolaAcceso = Acceso(lolaBachillerato, lolaGradoMedio, lolaPruebaAcceso, lolaMayor17);

        System.out.println("¿Puede acceder Luis? " + luisAcceso);
        System.out.println("¿Puede acceder María? " + mariaAcceso);
        System.out.println("¿Puede acceder Lola? " + lolaAcceso);
    }
}
