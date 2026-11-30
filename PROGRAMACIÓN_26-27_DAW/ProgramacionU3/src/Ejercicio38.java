public class Ejercicio38 {
    public static void main(String[] args){
        String SO = System.getProperty("os.name");
        String vSO = System.getProperty("os.version");
        String Arc = System.getProperty("os.arch");
        String User = System.getProperty("os.name");
        String Temp = System.getProperty("TMP");

        System.out.println("Información sobre el ordenador:");
        System.out.println("- Sistema operativo: " + SO);
        System.out.println("- Versión del sistema operativo: " + vSO);
        System.out.println("- Arquitectura del sistema operativo: " + Arc);
        System.out.println("- Usuario actual: " + User);
        System.out.println("- Carpeta de archivos temporales: " + Temp);
    }
}
