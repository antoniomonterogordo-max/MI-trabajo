package edu.prog.tema2.ejemplos;

public class funcionesIMC {
    /**
     * comentario javadoc omitido
     */
    public static double calcularImc(int peso, double altura) {
        return peso / (altura * altura);
    }

    /**
     * comentario javadoc omitido
     */
    public static String describirImc(double imc) {
        return imc < 16 ? "Infrapeso: delgadez severa" :
                imc < 17 ? "Infrapeso: delgadez moderada" :
                        imc < 18.5 ? "Infrapeso: delgadez aceptable" :
                                imc < 25 ? "Peso normal" :
                                        imc < 30 ? "Sobrepeso" :
                                                imc < 35 ? "Sobrepeso: tipo I" :
                                                        imc < 40 ? "Sobrepeso: tipo II" : "Sobrepeso: tipo III";
    }
}
