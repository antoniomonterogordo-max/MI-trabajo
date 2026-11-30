import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

public class Ejercicio18 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        int numero = 0;
        int filapar = 0;
        int columnapar = 0;
        int filaimpar = 0;
        int columnaimpar = 35;

        for (int i = 0; i < 21; i++) {

            if (i<=10){
                capaTexto.print(filapar,columnapar,numero + ") En clase no se juega");
                filapar++;
            }
            else if (i > 10) {
                capaTexto.print(filaimpar,columnaimpar,numero + ") En clase no se juega");
                filaimpar++;
            }
            numero++;
        }
        teclado.leerCaracter();
    }
}
