import daw.efectoimagen.EfectoBuilder;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio46 {
    public static void main(String[] args) {
        System.out.print("Introduce la ruta de la imagen: ");
        String ruta = new Scanner(System.in).nextLine();

        try {
            BufferedImage imagen = ImageIO.read(new File(ruta));

            if (imagen == null) {
                System.out.println("El archivo no es una imagen válida.");
                return;
            }

            EfectoBuilder builder = new EfectoBuilder(imagen)
                    .aplicarEfecto(EfectoBuilder.INVERTIR)
                    .aplicarEfecto(EfectoBuilder.BLURRED)
                    .aplicarEfecto(EfectoBuilder.ESCALA_GRISES);
            builder.build();

            JFrame ventana = new JFrame("Imagen final");
            ventana.add(new JLabel(new ImageIcon(ruta)));
            ventana.pack();
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setVisible(true);

        } catch (IOException e) {
            System.out.println("No se pudo leer la imagen: " + e.getMessage());
        }
    }
}
