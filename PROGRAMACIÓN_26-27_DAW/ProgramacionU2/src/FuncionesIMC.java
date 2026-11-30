public class FuncionesIMC {
    public static double calcularIMC(int peso, double altura){
        return altura < 0.5 || altura > 2.5? -1:
                peso < 1 || peso > 300? -2:
                        peso/(altura*altura);
    }
}
