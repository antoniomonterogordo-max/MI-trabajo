public class Ejercicio11 {
    public static void mostrarAlumno(String nombre, double notaFinal) {
        if (notaFinal >= 5.0) {
            System.out.println("Nota: " + notaFinal + ", aprobado");
        } else {
            System.out.println("Nota: " + notaFinal + ", suspenso");
        }
    }
    public static double nota(double horas, int faltas){
        double media = horas / 5.0;
        if (faltas < 10) {
            return media;
        } else if (faltas >= 10 && faltas < 20) {
            return media - 3.0;
        } else {
            return 0.0;
        }
    }
    public static void main(String[] args){
        final double luisHoras = 6.5 + 4.2 + 5.75 + 3.5 + 8;
        final int luisFaltas = 10;

        final double mariaHoras = 9 + 5 + 8 + 6 + 7.5;
        final int mariaFaltas = 2;


        final double lolaHoras = 7 + 9 + 8 + 5.75 + 9;
        final int lolaFaltas = 12;


        final double tobyHoras = 1 + 0 + 0.5 + 2 + 1;
        final int tobyFaltas = 38;

        double notaLuis = nota(luisHoras, luisFaltas);
        double notaMaria = nota(mariaHoras, mariaFaltas);
        double notaLola = nota(lolaHoras, lolaFaltas);
        double notaToby = nota(tobyHoras, tobyFaltas);

        mostrarAlumno("Luis", notaLuis);
        mostrarAlumno("María", notaMaria);
        mostrarAlumno("Lola", notaLola);
        mostrarAlumno("Toby", notaToby);

        int aprobados = 0;
        int suspensos = 0;

        if (notaLuis >= 5.0) {
            aprobados = aprobados + 1;
        } else {
            suspensos = suspensos + 1;
        }

        if (notaMaria >= 5.0) {
            aprobados = aprobados + 1;
        } else {
            suspensos = suspensos + 1;

        }if (notaLola >= 5.0) {
            aprobados = aprobados + 1;
        } else {
            suspensos = suspensos + 1;
        }if (notaToby >= 5.0) {
            aprobados = aprobados + 1;
        } else {
            suspensos = suspensos + 1;
        }

        double mediaClase = (notaLuis + notaLola + notaMaria + notaToby)/5;

        System.out.println("Alumnos aprovados: " + aprobados);
        System.out.println("Alumnoas suspensos: " + suspensos);
        System.out.println("Nota media de la clase: " + mediaClase);
    }
}
