public class Ejercicio6 {
    public static double total(double precio, int unidades, boolean clienteVIP){
        double subtotal = precio*unidades;
        double descuento = 0;
        double precioFinal = 0;
        double total = 0;
        if (clienteVIP){
            descuento = subtotal*0.1;
            precioFinal = subtotal-descuento;
            total = precioFinal;
        }else {
            if (subtotal>=100) {
                descuento = subtotal * 0.05;
                precioFinal = subtotal-descuento;
                total = precioFinal;
            }

        }
        return total;
    }
    public static void main(String[] args){
        double precio1 = 45;
        int unidades = 3;
        boolean clienteVIP1 = true;
        System.out.println("Ha salido de precio: " + total(precio1, unidades, clienteVIP1));

        double precio2 = 80;
        int unidades2 = 2;
        boolean clienteVIP2 = false;
        System.out.println("Ha salido de precio: " + total(precio2, unidades2, clienteVIP2));
    }
}
