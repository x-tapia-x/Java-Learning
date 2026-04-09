package ejemplos.contenedores.jsplitpane;

import java.awt.FlowLayout;
import java.awt.Panel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JSplitPane;

public class Ejem_01_JSplitPane {
    private static void crearYMostrar() {
        // Crear y configurar la ventana.
        final JFrame frame = new JFrame("Ejemplo de JSplitPane");
        frame.setSize(300, 300);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new FlowLayout());

        // Crear dos JComboBox con diferentes opciones.
        String[] opciones1 = {"A", "B", "C", "D", "E"};
        JComboBox<String> comboBox1 = new JComboBox<>(opciones1);

        String[] opciones2 = {"1", "2", "3", "4", "5"};
        JComboBox<String> comboBox2 = new JComboBox<>(opciones2);

        // Crear paneles para contener los JComboBox.
        Panel panel1 = new Panel();
        panel1.add(comboBox1);

        Panel panel2 = new Panel();
        panel2.add(comboBox2);

        // Crear el JSplitPane con orientación horizontal.
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panel1, panel2);

        // Agregar el JSplitPane al frame.
        frame.getContentPane().add(splitPane);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                crearYMostrar();
            }
        });
    }
}