package ejemplos.contenedores.jsplitpane;

import javax.swing.*;
import java.awt.*;

public class Ejem_02_JSplitPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame("JSplitPane Vertical");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear dos paneles con diferentes colores.
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(Color.CYAN);
        panelSuperior.add(new JLabel("Panel Superior"));

        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(Color.YELLOW);
        panelInferior.add(new JLabel("Panel Inferior"));

        // Crear un JSplitPane con orientación vertical.
        JSplitPane splitPaneVertical = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelSuperior, panelInferior);
        splitPaneVertical.setDividerLocation(150); // Establecer la posición del divisor.

        // Agregar el JSplitPane al frame.
        frame.add(splitPaneVertical);
        frame.setVisible(true);
    }
}