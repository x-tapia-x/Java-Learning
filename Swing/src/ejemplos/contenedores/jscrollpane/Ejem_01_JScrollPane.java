package ejemplos.contenedores.jscrollpane;

import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Ejem_01_JScrollPane {
    private static void crearYMostrarGUI() {
        // Crear la ventana principal
        JFrame frame = new JFrame("Ejemplo de JScrollPane");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new FlowLayout());

        // Crear un área de texto
        JTextArea areaDeTexto = new JTextArea(20, 20);

        // Crear un JScrollPane y agregar el área de texto
        JScrollPane scrollableTextArea = new JScrollPane(areaDeTexto);
        scrollableTextArea.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollableTextArea.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Agregar el JScrollPane al JFrame
        frame.getContentPane().add(scrollableTextArea);

        // Mostrar la ventana
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        // Ejecutar la GUI en el hilo de eventos
        javax.swing.SwingUtilities.invokeLater(() -> crearYMostrarGUI());
    }
}