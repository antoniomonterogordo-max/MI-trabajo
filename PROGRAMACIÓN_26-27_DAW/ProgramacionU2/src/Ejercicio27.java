public class Ejercicio27 {
    public static String mesSalida(int mes){
        return (mes == 1)? "enero":(mes == 2)? "febrero":(mes == 3)? "marzo":(mes == 4)? "abril":
                (mes == 5)? "mayo":(mes == 6)? "junio":(mes == 7)? "julio":(mes == 8)? "agosto":
                        (mes == 9)? "septiembre":(mes == 10)? "octubre":(mes == 11)? "noviembre": "diciembre";
    }

    public static void validarFecha(int dia, int mes, int año, String nombreMes) {
        boolean mesValido = mes >= 1 && mes <= 12;
        if (mesValido) {
            int diasMes = 31;
            if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
                diasMes = 30;
            } else if (mes == 2) {
                diasMes = 28;
            }
            boolean diaValido = dia >= 1 && dia <= diasMes;
            if (diaValido) {
                System.out.println("Fecha correcta: " + dia + " de " + nombreMes + " de " + año);
            } else {
                System.out.println("El dia no es válido.");
            }
        } else {
            System.out.println("El mes no es válido.");
        }
    }
    public static void main(String[] args) {
        int dia = 15;
        int mes = 2;
        int año = 2026;
        String nombreMes = mesSalida(mes);

        int dia2 = 28;
        int mes2 = 2;
        int año2 = 2026;
        String nombreMes2 = mesSalida(mes2);

        System.out.print("Primer usuario: ");
        validarFecha(dia, mes, año, nombreMes);

        System.out.print("Segundo usuario: ");
        validarFecha(dia2, mes2, año2, nombreMes2);
    }
}
