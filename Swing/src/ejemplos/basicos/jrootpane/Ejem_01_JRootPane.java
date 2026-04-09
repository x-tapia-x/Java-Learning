package ejemplos.basicos.jrootpane;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JRootPane;

public class Ejem_01_JRootPane {
    public static void main(String[] args) {
        // Crear un JFrame
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Obtener el JRootPane del JFrame
        JRootPane rootPane = frame.getRootPane();

        // Crear una barra de menús
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Archivo");
        menuBar.add(menu);
        menu.add("Abrir");
        menu.add("Cerrar");

        // Configurar la barra de menús en el JRootPane
        rootPane.setJMenuBar(menuBar);

        // Añadir un botón al contentPane
        rootPane.getContentPane().add(new JButton("Presióname"));

        // Ajustar el tamaño del JFrame y hacerlo visible
        frame.pack();
        frame.setVisible(true);
    }
}