package gestoresDeDisposición.ScrollPaneLayout;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

public class ScrollPaneLayout_ejer01 extends JFrame {
    public ScrollPaneLayout_ejer01() {
        super("Ejemplo de ScrollPane");

        // Cargar una imagen desde un archivo
        ImageIcon img = new ImageIcon("concierto.png");

        // Crear un JScrollPane que contiene una JLabel con la imagen
        JScrollPane scrollPane = new JScrollPane(new JLabel(img));

        // Agregar el JScrollPane al JFrame
        getContentPane().add(scrollPane);

        // Configurar el tamaño de la ventana
        setSize(300, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ScrollPaneLayout_ejer01();
    }
}