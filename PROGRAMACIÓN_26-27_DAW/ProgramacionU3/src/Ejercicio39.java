public class Ejercicio39 {
    public static void main(String[] args){
        int nucleos = Runtime.getRuntime().availableProcessors();
        long memoriaAsocciada = Runtime.getRuntime().totalMemory();
        System.out.println("Nucleos: " + nucleos);
        System.out.println("Memoria asociada: " + memoriaAsocciada);
    }
}
