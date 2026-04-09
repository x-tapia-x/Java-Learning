package ejemplos.basicos.jrootpane;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRootPane;

public class Ejem_02_JRootPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo GlassPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Obtener el JRootPane
        JRootPane rootPane = frame.getRootPane();

        // Configurar el glassPane
        JPanel glassPane = new JPanel();
        glassPane.setOpaque(false); // Hacer transparente
        glassPane.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.out.println("Clic interceptado por glassPane");
            }
        });
        rootPane.setGlassPane(glassPane);
        glassPane.setVisible(true);

        // Añadir un botón al contentPane
        JButton boton = new JButton("Botón principal");
        rootPane.getContentPane().add(boton);

        // Ajustar el tamaño del JFrame y hacerlo visible
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}