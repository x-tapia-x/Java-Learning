package ejemplos.contenedores.jviewport;

import java.awt.Dimension;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Ejem_02_JViewport {
    public static void main(String[] args) {
        // Crear el marco
        JFrame frame = new JFrame("JViewport con ChangeListener");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear un JLabel grande para desplazarse
        JLabel label = new JLabel("Área grande para hacer scroll");
        label.setPreferredSize(new Dimension(800, 600));
        JScrollPane scrollPane = new JScrollPane(label);

        // Añadir un ChangeListener al viewport del JScrollPane
        scrollPane.getViewport().addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                JViewport viewport = (JViewport) e.getSource();
                System.out.println("Posición de la vista: " + viewport.getViewPosition());
            }
        });

        // Configurar el marco
        frame.add(scrollPane);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}
