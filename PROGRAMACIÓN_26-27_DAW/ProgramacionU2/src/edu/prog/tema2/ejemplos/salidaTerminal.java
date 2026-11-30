package edu.prog.tema2.ejemplos;

public class salidaTerminal {
    /** comentario javadoc omitido */
    public static void analizarPersona(String nombre, int peso, double altura) {
        double imc = funcionesIMC.calcularImc(peso, altura);
        String descripcion = funcionesIMC.describirImc(imc);
        System.out.println("El imc de " + nombre + " es: " + imc + " que corresponde a: " + descripcion);
    }
}
